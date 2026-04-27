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
import com.example.stud_fin_literacy.data.ScenarioProgressStorage
import com.example.stud_fin_literacy.model.StudentState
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
import com.example.stud_fin_literacy.data.UserResultStorage

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Stud_Fin_LiteracyTheme {
                var screen by remember {
                    mutableStateOf<GameScreenState>(GameScreenState.Start)
                }

                var currentUser by remember { mutableStateOf("Гость") }
                var currentGuest by remember { mutableStateOf(true) }

                val backStack = remember { mutableListOf<GameScreenState>() }
                val gameVm: GameViewModel = viewModel()

                val context = LocalContext.current

                val storage = remember {
                    ScenarioProgressStorage(context)
                }

                val resultStorage = remember {
                    UserResultStorage(context)
                }

                val scope = rememberCoroutineScope()

                fun navigate(new: GameScreenState) {
                    backStack.add(screen)
                    screen = new
                }

                fun back() {
                    if (backStack.isNotEmpty()) {
                        screen = backStack.removeAt(backStack.lastIndex)
                    }
                }

                when (val s = screen) {

                    GameScreenState.Start ->
                        StartScreen(
                            onLogin = { navigate(GameScreenState.Login) },
                            onRegister = { navigate(GameScreenState.Register) },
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

                    GameScreenState.Login ->
                        LoginScreen(
                            onLogin = { login, _ ->
                                currentUser = login
                                currentGuest = false
                                navigate(
                                    GameScreenState.Menu(
                                        user = currentUser,
                                        isGuest = false
                                    )
                                )
                            },
                            onBack = { back() }
                        )

                    GameScreenState.Register ->
                        RegisterScreen(
                            onRegister = { name, _, _ ->
                                currentUser = name
                                currentGuest = false
                                navigate(
                                    GameScreenState.Menu(
                                        user = currentUser,
                                        isGuest = false
                                    )
                                )
                            },
                            onBack = { back() }
                        )

                    is GameScreenState.Menu ->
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
                            onChangeName = {
                                screen = GameScreenState.Start
                            },
                            onExit = { finish() },
                            onProgress = {
                                navigate(
                                    GameScreenState.Progress(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            }
                        )
                    is GameScreenState.Progress ->
                        ProgressScreen(
                            userName = s.user,
                            storage = resultStorage,
                            onBack = { back() }
                        )

                    is GameScreenState.Scenario ->
                        ScenarioSelectScreen(
                            onSelect = { scenario ->
                                scope.launch {
                                    val saved = storage.load()

                                    if (
                                        saved != null &&
                                        saved.user == s.user &&
                                        saved.scenario == scenario.name
                                    ) {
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
                            onBack = { back() }
                        )

                    is GameScreenState.Game ->
                        GameScreen(
                            vm = gameVm,
                            userName = s.user,
                            scenario = s.scenario,
                            onBack = { back() },
                            onSave = {
                                scope.launch {
                                    storage.save(
                                        user = s.user,
                                        scenario = s.scenario,
                                        state = gameVm.state,
                                        finished = gameVm.finished,
                                        win = gameVm.win,
                                        progress = gameVm.progress
                                    )
                                }
                            },
                            onRestart = {
                                scope.launch {
                                    storage.clear()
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

                    GameScreenState.Test ->
                        TestScreen(
                            onBack = { back() },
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

                    is GameScreenState.TestResult ->
                        TestResultScreen(
                            score = s.score,
                            onMenu = {
                                scope.launch {
                                    resultStorage.saveTestResult(s.score)
                                }

                                navigate(
                                    GameScreenState.Menu(
                                        user = s.user,
                                        isGuest = s.isGuest
                                    )
                                )
                            }
                        )

                    is GameScreenState.ScenarioResult -> {

                        val quality = gameVm.getQuality(s.score)

                        ResultScreen(
                            win = s.win,
                            score = s.score,
                            quality = quality,
                            onMenu = {
                                scope.launch {
                                    resultStorage.saveScenarioResult(
                                        scenarioTitle = s.scenarioTitle,
                                        win = s.win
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
                }
            }
        }
    }
}