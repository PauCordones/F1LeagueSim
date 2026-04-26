import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(viewModel: MainViewModel) {

    Column(modifier = Modifier.padding(16.dp)) {

        Text("F1 Manager", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // INPUTS
        OutlinedTextField(
            value = viewModel.idPilot,
            onValueChange = { viewModel.idPilot = it },
            label = { Text("ID Pilot") }
        )

        OutlinedTextField(
            value = viewModel.nomPilot,
            onValueChange = { viewModel.nomPilot = it },
            label = { Text("Nom Pilot") }
        )

        OutlinedTextField(
            value = viewModel.numeroPilot,
            onValueChange = { viewModel.numeroPilot = it },
            label = { Text("Número") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { viewModel.crearPilot() }) {
            Text("Crear Pilot")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(viewModel.missatge)

        Spacer(modifier = Modifier.height(16.dp))

        // LLISTA DE PILOTS
        Text("Pilots:")

        viewModel.pilots.forEach {
            Text("- ${it.mostrarInfo()}")
        }
    }
}