package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Unit Test Dasar — Counter")
        Text("Buka: composeApp/src/commonTest/kotlin/.../p11/solusi/CounterTestSolusi.kt")
        Text("Solusi ini menguji increment, decrement (minimum 0), dan reset menggunakan pola Arrange-Act-Assert.")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Test Double — Fake ClockProvider")
        Text("Buka: composeApp/src/commonTest/kotlin/.../p11/solusi/SessionLoggerTestSolusi.kt")
        Text("Solusi ini menggunakan FakeClockProvider dengan delegasi Interface ke TestTimeSource agar elapsed time dapat diuji secara deterministik.")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Koin DI Module")
        Text("Buka: composeApp/src/commonTest/kotlin/.../p11/solusi/KoinModuleTestSolusi.kt")
        Text("Solusi ini memverifikasi resolusi dependency injection Koin menggunakan KoinTest dan by inject().")
    }
}
