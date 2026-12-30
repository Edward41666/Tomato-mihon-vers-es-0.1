package eu.kanade.presentation.more.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.theme.TachiyomiPreviewTheme
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.material.padding
import tachiyomi.presentation.core.i18n.stringResource

private data class CreditProject(
    val name: String,
    val subtitle: String,
    val url: String,
)

internal class CreditsStep : OnboardingStep {

    override val isComplete: Boolean = true

    @Composable
    override fun Content() {
        val handler = LocalUriHandler.current

        val projects = listOf(
            CreditProject(
                name = stringResource(MR.strings.onboarding_credits_animetail),
                subtitle = stringResource(MR.strings.onboarding_credits_animetail_sub),
                url = "https://github.com/Animetailapp/Animetail",
            ),
            CreditProject(
                name = stringResource(MR.strings.onboarding_credits_mihon),
                subtitle = stringResource(MR.strings.onboarding_credits_mihon_sub),
                url = "https://github.com/mihonapp/mihon",
            ),
            CreditProject(
                name = stringResource(MR.strings.onboarding_credits_aniyomi),
                subtitle = stringResource(MR.strings.onboarding_credits_aniyomi_sub),
                url = "https://github.com/aniyomiorg/aniyomi",
            ),
            CreditProject(
                name = stringResource(MR.strings.onboarding_credits_tachiyomi),
                subtitle = stringResource(MR.strings.onboarding_credits_tachiyomi_sub),
                url = "https://github.com/tachiyomiorg/tachiyomi",
            ),
        )

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.padding.small),
        ) {
            Text(
                text = stringResource(MR.strings.onboarding_credits_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            projects.forEach { project ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { handler.openUri(project.url) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        ),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = project.name,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                            Text(
                                text = stringResource(MR.strings.onboarding_credits_open),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    Text(
                        text = project.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun CreditsStepPreview() {
    TachiyomiPreviewTheme {
        CreditsStep().Content()
    }
}
