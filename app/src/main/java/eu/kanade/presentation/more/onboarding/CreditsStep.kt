package eu.kanade.presentation.more.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
    val nameRes: Int,
    val subtitleRes: Int,
    val url: String,
)

private val PROJECTS = listOf(
    CreditProject(
        nameRes = MR.strings.onboarding_credits_animetail,
        subtitleRes = MR.strings.onboarding_credits_animetail_sub,
        url = "https://github.com/Animetailapp/Animetail",
    ),
    CreditProject(
        nameRes = MR.strings.onboarding_credits_mihon,
        subtitleRes = MR.strings.onboarding_credits_mihon_sub,
        url = "https://github.com/mihonapp/mihon",
    ),
    CreditProject(
        nameRes = MR.strings.onboarding_credits_aniyomi,
        subtitleRes = MR.strings.onboarding_credits_aniyomi_sub,
        url = "https://github.com/aniyomiorg/aniyomi",
    ),
    CreditProject(
        nameRes = MR.strings.onboarding_credits_tachiyomi,
        subtitleRes = MR.strings.onboarding_credits_tachiyomi_sub,
        url = "https://github.com/tachiyomiorg/tachiyomi",
    ),
)

internal class CreditsStep : OnboardingStep {

    override val isComplete: Boolean = true

    @Composable
    override fun Content() {
        val handler = LocalUriHandler.current

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.padding.small),
        ) {
            Text(
                text = stringResource(MR.strings.onboarding_credits_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            PROJECTS.forEach { project ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { handler.openUri(project.url) },
                        colors = Button.defaultButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        ),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                        ) {
                            Text(text = stringResource(project.nameRes))
                            Text(
                                text = stringResource(MR.strings.onboarding_credits_open),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    Text(
                        text = stringResource(project.subtitleRes),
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
