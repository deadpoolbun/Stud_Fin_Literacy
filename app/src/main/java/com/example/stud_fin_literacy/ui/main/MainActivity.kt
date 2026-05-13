package com.example.stud_fin_literacy.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stud_fin_literacy.database.AppDatabase
import com.example.stud_fin_literacy.model.StudentState
import com.example.stud_fin_literacy.repository.AppRepository
import com.example.stud_fin_literacy.ui.GameScreen
import com.example.stud_fin_literacy.ui.LoginScreen
import com.example.stud_fin_literacy.ui.ProgressScreen
import com.example.stud_fin_literacy.ui.RegisterScreen
import com.example.stud_fin_literacy.ui.StartScreen
import com.example.stud_fin_literacy.ui.TestResultScreen
import com.example.stud_fin_literacy.ui.TestScreen
import com.example.stud_fin_literacy.ui.navigation.GameScreenState
import com.example.stud_fin_literacy.ui.screens.MainMenuScreen
import com.example.stud_fin_literacy.ui.screens.ResultScreen
import com.example.stud_fin_literacy.ui.screens.ScenarioSelectScreen
import com.example.stud_fin_literacy.ui.theme.Stud_Fin_LiteracyTheme
import com.example.stud_fin_literacy.viewmodel.GameViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Stud_Fin_LiteracyTheme {

                var screen by remember {
                    mutableStateOf<GameScreenState>(GameScreenState.Start)
                }

                var currentUser by remember {
                    mutableStateOf("Гость")
                }

                var currentGuest by remember {
                    mutableStateOf(true)
                }

                val context = LocalContext.current

                val db = remember {
                    AppDatabase.getDatabase(context)
                }

                val repository = remember {
                    AppRepository(db)
                }

                val scope = rememberCoroutineScope()

                val gameVm: GameViewModel = viewModel()

                val backStack = remember {
                    mutableListOf<GameScreenState>()
                }

                fun navigate(newScreen: GameScreenState) {
                    backStack.add(screen)
                    screen = newScreen
                }

                fun back() {
                    if (backStack.isNotEmpty()) {
                        screen = backStack.removeAt(backStack.lastIndex)
                    }
                }

                when (val s = screen) {

                    GameScreenState.Start -> {
                        StartScreen(
                            onLogin = {
                                navigate(GameScreenState.Login)
                            },
                            onRegister = {
                                navigate(GameScreenState.Register)
                            },
                            onGuest = {
                                currentUser = "Гость"
                                currentGuest = true

                                navigate(
                                    GameScreenState.Menu(
                                        user = currentUser,
                                        isGuest = true
                                    )
                                )
                            }
                        )
                    }

                    GameScreenState.Login -> {
                        LoginScreen(
                            onLogin = { login, password ->
                                scope.launch {
                                    val user = repository.login(
                                        login = login,
                                        password = password
                                    )

                                    if (user != null) {
                                        currentUser = user.login
                                        currentGuest = false

                                        navigate(
                                            GameScreenState.Menu(
                                                user = currentUser,
                                                isGuest = false
                                            )
                                        )
                                    }
                                }
                            },
                            onBack = {
                                back()
                            }
                        )
                    }

                    GameScreenState.Register -> {
                        RegisterScreen(
                            onRegister = { name, login, password ->
                                scope.launch {
                                    val success = repository.register(
                                        name = name,
                                        login = login,
                                        password = password
                                    )

                                    if (success) {
                                        currentUser = login
                                        currentGuest = false

                                        navigate(
                                            GameScreenState.Menu(
                                                user = currentUser,
                                                isGuest = false
                                            )
                                        )
                                    }
                                }
                            },
                            onBack = {
                                back()
                            }
                        )
                    }

                    is GameScreenState.Menu -> {
                        MainMenuScreen(
                            userName = s.user,
                            onScenario = {
                                navigate(
                                    GameScreenState.Scenario(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            },
                            onTest = {
                                navigate(GameScreenState.Test)
                            },
                            onProgress = {
                                navigate(
                                    GameScreenState.Progress(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            },
                            onChangeName = {
                                screen = GameScreenState.Start
                            },
                            onExit = {
                                finish()
                            }
                        )
                    }

                    is GameScreenState.Scenario -> {
                        ScenarioSelectScreen(
                            onSelect = { scenario ->
                                scope.launch {
                                    val saved = repository.loadScenarioProgress(
                                        userLogin = s.user,
                                        scenario = scenario
                                    )

                                    if (saved != null) {
                                        gameVm.restoreScenario(
                                            restoredState = StudentState(
                                                money = saved.money,
                                                knowledge = saved.knowledge,
                                                stress = saved.stress,
                                                day = saved.day,
                                                actionsDone = saved.actionsDone
                                            ),
                                            restoredFinished = saved.finished,
                                            restoredWin = saved.win,
                                            restoredProgress = saved.progress
                                        )
                                    } else {
                                        gameVm.reset()
                                    }

                                    navigate(
                                        GameScreenState.Game(
                                            user = s.user,
                                            scenario = scenario,
                                            isGuest = s.isGuest
                                        )
                                    )
                                }
                            },
                            onBack = {
                                back()
                            }
                        )
                    }

                    is GameScreenState.Game -> {
                        GameScreen(
                            vm = gameVm,
                            userName = s.user,
                            scenario = s.scenario,
                            onBack = {
                                back()
                            },
                            onSave = {
                                scope.launch {
                                    repository.saveScenarioProgress(
                                        userLogin = s.user,
                                        scenario = s.scenario,
                                        state = gameVm.state,
                                        progress = gameVm.progress,
                                        finished = gameVm.finished,
                                        win = gameVm.win
                                    )
                                }
                            },
                            onRestart = {
                                scope.launch {
                                    repository.clearScenarioProgress(
                                        userLogin = s.user,
                                        scenario = s.scenario
                                    )
                                }

                                gameVm.reset()
                            },
                            onFinish = { win ->
                                val score = gameVm.calculateScore()

                                navigate(
                                    GameScreenState.ScenarioResult(
                                        user = s.user,
                                        scenarioTitle = s.scenario.title,
                                        win = win,
                                        score = score,
                                        isGuest = s.isGuest
                                    )
                                )
                            }
                        )
                    }

                    GameScreenState.Test -> {
                        TestScreen(
                            onBack = {
                                back()
                            },
                            onFinish = { score ->
                                navigate(
                                    GameScreenState.TestResult(
                                        user = currentUser,
                                        score = score,
                                        isGuest = currentGuest
                                    )
                                )
                            }
                        )
                    }

                    is GameScreenState.TestResult -> {
                        TestResultScreen(
                            score = s.score,
                            onMenu = {
                                val level = when {
                                    s.score <= 1 -> "Начальный уровень"
                                    s.score == 2 -> "Средний уровень"
                                    else -> "Хороший уровень"
                                }

                                scope.launch {
                                    repository.saveTestResult(
                                        userLogin = s.user,
                                        score = s.score,
                                        level = level
                                    )
                                }

                                navigate(
                                    GameScreenState.Menu(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            }
                        )
                    }

                    is GameScreenState.ScenarioResult -> {
                        val quality = gameVm.getQuality(s.score)

                        ResultScreen(
                            win = s.win,
                            score = s.score,
                            quality = quality,
                            onMenu = {
                                scope.launch {
                                    repository.saveScenarioResult(
                                        userLogin = s.user,
                                        scenarioTitle = s.scenarioTitle,
                                        win = s.win,
                                        score = s.score,
                                        quality = quality
                                    )
                                }

                                navigate(
                                    GameScreenState.Menu(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            }
                        )
                    }

                    is GameScreenState.Progress -> {
                        ProgressScreen(
                            userName = s.user,
                            repository = repository,
                            onBack = {
                                back()
                            }
                        )
                    }
                }
            }
        }
    }
}