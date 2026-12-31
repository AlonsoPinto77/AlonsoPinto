package com.sergiopinto.portfolio.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.outlined.Close
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sergiopinto.portfolio.model.ContactRow
import com.sergiopinto.portfolio.model.PortfolioContent
import com.sergiopinto.portfolio.model.ProjectItem
import com.sergiopinto.portfolio.model.TechnicalChallengeProject
import com.sergiopinto.portfolio.theme.LocalPortfolioColors
import com.sergiopinto.portfolio.theme.OneUiShapes
import com.sergiopinto.portfolio.theme.PortfolioTheme
import kotlinx.coroutines.launch

@Composable
fun PortfolioApp() {
    var darkTheme by remember { mutableStateOf(true) }
    var expandedImage by remember { mutableStateOf<DrawableResource?>(null) }

    PortfolioTheme(darkTheme = darkTheme) {
        val colors = LocalPortfolioColors.current
        val listState = rememberLazyListState()
        val scope = rememberCoroutineScope()

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
        ) {
            val isWide = maxWidth >= 880.dp
            val horizontalPadding = if (isWide) 40.dp else 18.dp

            Column(modifier = Modifier.fillMaxSize()) {
                TopNavBar(
                    isWide = isWide,
                    darkTheme = darkTheme,
                    onToggleTheme = { darkTheme = !darkTheme },
                    onNavigateProjects = { scope.launch { listState.animateScrollToItem(1) } },
                    onNavigateLab = {scope.launch { listState.animateScrollToItem(2) }},
                    onNavigateStack = { scope.launch { listState.animateScrollToItem(3) } },
                    onNavigateContact = { scope.launch { listState.animateScrollToItem(4) } }
                )

                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    contentPadding = PaddingValues(
                        start = horizontalPadding,
                        end = horizontalPadding,
                        top = 28.dp,
                        bottom = 48.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(28.dp)
                ) {
                    item(key = "hero") {
                        Box(modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth()) {
                            HeroSection(isWide = isWide)
                        }
                    }

                    item(key = "projects") {
                        Box(modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth()) {
                            ProjectsGrid(
                                isWide = isWide,
                                onImageClick = { expandedImage = it }
                            )
                        }
                    }

                    item(key = "personal_projects") {
                        Box(modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth()) {
                            PersonalProjectsSection(
                                onImageClick = { expandedImage = it }
                            )
                        }
                    }

                    item(key = "stack") {
                        Box(modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth()) {
                            TechStackSection()
                        }
                    }

                    item(key = "contact_education") {
                        Box(modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth()) {
                            ContactAndEducationSection(isWide = isWide)
                        }
                    }

                    item(key = "footer") {
                        Box(
                            modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            FooterSection()
                        }
                    }
                }
            }
            ExpandedImageOverlay(
                image = expandedImage,
                onDismiss = { expandedImage = null }
            )
        }
    }
}

@Composable
private fun TopNavBar(
    isWide: Boolean,
    darkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onNavigateProjects: () -> Unit,
    onNavigateLab: () ->Unit,
    onNavigateStack: () -> Unit,
    onNavigateContact: () -> Unit
) {
    val colors = LocalPortfolioColors.current

    Surface(
        color = colors.topBarBg,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = if (isWide) 40.dp else 18.dp, vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.widthIn(max = 1140.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f, fill = false)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = PortfolioContent.HEADER_NAME,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.6.sp
                                ),
                                color = colors.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (isWide) {
                                Surface(
                                    shape = OneUiShapes.Pill,
                                    color = colors.chipBg,
                                    border = BorderStroke(1.dp, colors.cardBorder)
                                ) {
                                    Text(
                                        text = "Kotlin / Compose",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = colors.cobaltSoftText,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = PortfolioContent.ROLE_SUBTITLE,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textSecondary
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(if (isWide) 18.dp else 8.dp)
                    ) {
                        if (isWide) {
                            NavLink("Projects", onNavigateProjects)
                            NavLink("Projects", onNavigateLab)
                            NavLink("Stack", onNavigateStack)
                            NavLink("Contact & Education", onNavigateContact)

                            Surface(
                                shape = OneUiShapes.Pill,
                                color = colors.cobaltPillBg,
                                border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = "Built with Compose Multiplatform · Wasm",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.cobaltSoftText,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        IconButton(onClick = onToggleTheme) {
                            Icon(
                                imageVector = if (darkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                                contentDescription = "Toggle theme",
                                tint = colors.textSecondary
                            )
                        }
                    }
                }
            }
            HorizontalDivider(color = colors.divider, thickness = 1.dp)
        }
    }
}

@Composable
private fun NavLink(label: String, onClick: () -> Unit) {
    val colors = LocalPortfolioColors.current
    Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = colors.textSecondary,
        modifier = Modifier
            .clip(OneUiShapes.Pill)
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 6.dp)
    )
}

@Composable
private fun HeroSection(isWide: Boolean) {
    val colors = LocalPortfolioColors.current

    if (isWide) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            HeroIntro(modifier = Modifier.weight(1.35f).padding(end = 28.dp))
            NdaNoticeBanner(modifier = Modifier.weight(0.95f))
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            HeroIntro(modifier = Modifier.fillMaxWidth())
            NdaNoticeBanner(modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun HeroIntro(modifier: Modifier = Modifier) {
    val colors = LocalPortfolioColors.current

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            text = PortfolioContent.FULL_NAME,
            style = MaterialTheme.typography.headlineLarge,
            color = colors.textPrimary
        )
        Text(
            text = PortfolioContent.ROLE_SUBTITLE,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium),
            color = colors.textSecondary
        )
        Surface(
            shape = OneUiShapes.Pill,
            color = colors.cobaltPillBg,
            border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.4f))
        ) {
            Text(
                text = PortfolioContent.EXPERIENCE_BADGE,
                style = MaterialTheme.typography.labelMedium,
                color = colors.cobaltSoftText,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = PortfolioContent.BIO,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary
        )
    }
}

@Composable
private fun NdaNoticeBanner(modifier: Modifier = Modifier) {
    val colors = LocalPortfolioColors.current

    Surface(
        modifier = modifier,
        shape = OneUiShapes.Banner,
        color = colors.cobaltPillBg.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(colors.cobaltPrimary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = "NDA Notice",
                    tint = colors.cobaltSoftText,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = PortfolioContent.NDA_TITLE,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.cobaltSoftText
                )
                Text(
                    text = PortfolioContent.NDA_SUBTITLE,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary
                )
            }
        }
    }
}

@Composable
private fun ProjectsGrid(
    isWide: Boolean,
    onImageClick: (DrawableResource) -> Unit) {
    val colors = LocalPortfolioColors.current
    val projects = PortfolioContent.projects

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            text = "FEATURED PROJECTS (CLICK ANY CARD FOR ARCHITECTURE DETAILS)",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color = colors.textMuted
        )

        if (isWide) {
            Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                projects.chunked(2).forEach { rowProjects ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        rowProjects.forEach { project ->
                            ProjectCard(
                                project = project,
                                onImageClick = onImageClick,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowProjects.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                projects.forEach { project ->
                    ProjectCard(
                        project = project,
                        onImageClick = onImageClick,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProjectCard(
    project: ProjectItem,
    onImageClick: (DrawableResource) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalPortfolioColors.current
    var expanded by remember(project.id) { mutableStateOf(false) }
    val chevronRotation by animateFloatAsState(targetValue = if (expanded) 180f else 0f)

    val borderColor = if (project.isFeatured || expanded) {
        colors.cardBorderHighlight
    } else {
        colors.cardBorder
    }

    Surface(
        modifier = modifier
            .clip(OneUiShapes.Card)
            .clickable { expanded = !expanded },
        shape = OneUiShapes.Card,
        color = colors.cardSurface,
        border = BorderStroke(if (project.isFeatured || expanded) 1.5.dp else 1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = project.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.textPrimary
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(vertical = 3.dp)
                    ) {
                        Text(
                            text = project.locationAndPeriod,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textMuted
                        )
                        Surface(
                            shape = OneUiShapes.Pill,
                            color = colors.cobaltPillBg,
                            border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = project.roleBadge,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.cobaltSoftText,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Icon(
                    imageVector = Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Collapse details" else "Expand details",
                    tint = colors.textSecondary,
                    modifier = Modifier
                        .size(22.dp)
                        .rotate(chevronRotation)
                )
            }

            Text(
                text = project.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary
            )
            if (project.screenshots.isNotEmpty()) {
                ProjectScreenshotsRow(
                    screenshots = project.screenshots,
                    onImageClick = onImageClick
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .clip(OneUiShapes.Banner)
                        .background(colors.cardSurfaceElevated)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "The Challenge",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.cobaltSoftText
                    )
                    Text(
                        text = project.challenge,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textSecondary
                    )
                    HorizontalDivider(color = colors.divider)
                    Text(
                        text = "Key Contributions",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.cobaltSoftText
                    )
                    project.contributions.forEach { bullet ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.cobaltSoftText
                            )
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.textSecondary
                            )
                        }
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                project.tags.forEach { tag ->
                    Surface(
                        shape = OneUiShapes.Pill,
                        color = colors.chipBg,
                        border = BorderStroke(1.dp, colors.cardBorder)
                    ) {
                        Text(
                            text = tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.chipText,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TechStackSection() {
    val colors = LocalPortfolioColors.current
    val categories = PortfolioContent.skillCategories
    var selectedCategory by remember { mutableStateOf("All") }

    val displayedSkills = remember(selectedCategory) {
        if (selectedCategory == "All") {
            categories.flatMap { it.skills }
        } else {
            categories.firstOrNull { it.name == selectedCategory }?.skills.orEmpty()
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "TECHNICAL STACK",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color = colors.textMuted
        )

        Surface(
            shape = OneUiShapes.Card,
            color = colors.cardSurface,
            border = BorderStroke(1.dp, colors.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val filterNames = listOf("All") + categories.map { it.name }
                    filterNames.forEach { filter ->
                        val isSelected = filter == selectedCategory
                        Surface(
                            shape = OneUiShapes.Pill,
                            color = if (isSelected) colors.cobaltPrimary else colors.chipBg,
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) colors.cobaltPrimary else colors.cardBorder
                            ),
                            modifier = Modifier
                                .clip(OneUiShapes.Pill)
                                .clickable { selectedCategory = filter }
                        ) {
                            Text(
                                text = filter,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) androidx.compose.ui.graphics.Color.White else colors.textSecondary,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                    }
                }

                HorizontalDivider(color = colors.divider)

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    displayedSkills.forEach { skill ->
                        Surface(
                            shape = OneUiShapes.Pill,
                            color = colors.cardSurfaceElevated,
                            border = BorderStroke(1.dp, colors.cardBorder)
                        ) {
                            Text(
                                text = skill,
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.textPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactAndEducationSection(isWide: Boolean) {
    if (isWide) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.Top
        ) {
            ContactTableCard(modifier = Modifier.weight(1.1f))
            EducationCard(modifier = Modifier.weight(0.9f))
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            ContactTableCard(modifier = Modifier.fillMaxWidth())
            EducationCard(modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun ContactTableCard(modifier: Modifier = Modifier) {
    val colors = LocalPortfolioColors.current
    val uriHandler = LocalUriHandler.current

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "CONTACT INFORMATION",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color = colors.textMuted
        )

        Surface(
            shape = OneUiShapes.Card,
            color = colors.cardSurface,
            border = BorderStroke(1.dp, colors.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                PortfolioContent.contactRows.forEachIndexed { index, row ->
                    ContactTableRow(
                        row = row,
                        onClick = row.uri?.let { target -> { uriHandler.openUri(target) } }
                    )
                    if (index < PortfolioContent.contactRows.lastIndex) {
                        HorizontalDivider(
                            color = colors.divider,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactTableRow(
    row: ContactRow,
    onClick: (() -> Unit)?
) {
    val colors = LocalPortfolioColors.current
    val rowModifier = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 22.dp, vertical = 15.dp)
    } else {
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 15.dp)
    }

    Row(
        modifier = rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = row.label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = colors.textPrimary,
            modifier = Modifier.width(104.dp)
        )
        Text(
            text = row.value,
            style = MaterialTheme.typography.bodyMedium,
            color = if (onClick != null) colors.cobaltSoftText else colors.textSecondary,
            modifier = Modifier.weight(1f)
        )
        if (onClick != null) {
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Outlined.OpenInNew,
                contentDescription = "Open ${row.label}",
                tint = colors.cobaltSoftText,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
private fun EducationCard(modifier: Modifier = Modifier) {
    val colors = LocalPortfolioColors.current
    val uriHandler = LocalUriHandler.current
    val edu = PortfolioContent.education

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "EDUCATION & TRAINING",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color = colors.textMuted
        )

        Surface(
            shape = OneUiShapes.Card,
            color = colors.cardSurface,
            border = BorderStroke(1.dp, colors.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(colors.cobaltPillBg)
                        .border(1.dp, colors.cobaltPrimary.copy(alpha = 0.4f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.School,
                        contentDescription = "Education",
                        tint = colors.cobaltSoftText,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = edu.degree,
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textPrimary
                    )
                    Text(
                        text = edu.institution,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.textSecondary
                    )
                    Text(
                        text = edu.locationAndPeriod,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(OneUiShapes.Pill)
                            .clickable { uriHandler.openUri(edu.websiteUri) }
                            .padding(vertical = 2.dp)
                    ) {
                        Text(
                            text = edu.websiteLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.cobaltSoftText
                        )
                        Icon(
                            imageVector = Icons.Outlined.OpenInNew,
                            contentDescription = "Open university website",
                            tint = colors.cobaltSoftText,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FooterSection() {
    val colors = LocalPortfolioColors.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(top = 8.dp)
    ) {
        HorizontalDivider(color = colors.divider)
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Built 100% in Kotlin with Compose Multiplatform for Web (WebAssembly / WasmJs) · Responsive UI rendered via Skia",
            style = MaterialTheme.typography.labelSmall,
            color = colors.textMuted
        )
    }
}

@Composable
private fun ProjectScreenshotsRow(
    screenshots: List<DrawableResource>,
    onImageClick: (DrawableResource) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        screenshots.take(3).forEach { imageRes ->
            InteractiveScreenshotItem(
                imageRes = imageRes,
                onClick = { onImageClick(imageRes) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun InteractiveScreenshotItem(
    imageRes: DrawableResource,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalPortfolioColors.current
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val scale by animateFloatAsState(
        targetValue = if (isHovered) 1.06f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
    )
    val borderColor by animateColorAsState(
        targetValue = if (isHovered) colors.cobaltPrimary else colors.cardBorder
    )

    Surface(
        modifier = modifier
            .aspectRatio(16f / 10f)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .hoverable(interactionSource = interactionSource)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = colors.cardSurfaceElevated,
        border = BorderStroke(if (isHovered) 2.dp else 1.dp, borderColor),
        shadowElevation = if (isHovered) 10.dp else 0.dp
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = "App screenshot",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
private fun ExpandedImageOverlay(
    image: DrawableResource?,
    onDismiss: () -> Unit
) {
    val colors = LocalPortfolioColors.current

    AnimatedVisibility(
        visible = image != null,
        enter = fadeIn() + scaleIn(
            initialScale = 0.85f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        ),
        exit = fadeOut() + scaleOut(targetScale = 0.9f)
    ) {
        if (image != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.84f))
                    .clickable(onClick = onDismiss)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = OneUiShapes.Card,
                    color = colors.cardSurface,
                    border = BorderStroke(2.dp, colors.cobaltPrimary),
                    shadowElevation = 24.dp,
                    modifier = Modifier
                        .widthIn(max = 920.dp)
                        .heightIn(max = 680.dp)
                        .clickable(enabled = false) {} // Evita cerrar al tocar la imagen
                ) {
                    Box {
                        Image(
                            painter = painterResource(image),
                            contentDescription = "Expanded screenshot",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                                .clip(RoundedCornerShape(18.dp))
                        )
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.65f))
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Close preview",
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PersonalProjectsSection(
    onImageClick: (DrawableResource) -> Unit
) {
    val colors = LocalPortfolioColors.current

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "TECHNICAL LAB & OPEN SOURCE (PUBLIC CODE)",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
            color = colors.textMuted
        )

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            PortfolioContent.personalProjects.forEach { project ->
                TechnicalChallengeCard(
                    project = project,
                    onImageClick = onImageClick
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TechnicalChallengeCard(
    project: TechnicalChallengeProject,
    onImageClick: (DrawableResource) -> Unit
) {
    val colors = LocalPortfolioColors.current
    val uriHandler = LocalUriHandler.current

    Surface(
        shape = OneUiShapes.Card,
        color = colors.cardSurface,
        border = BorderStroke(1.5.dp, colors.cobaltPrimary.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.textPrimary
                )
                Surface(
                    shape = OneUiShapes.Pill,
                    color = colors.cobaltPillBg,
                    border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = project.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.cobaltSoftText,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = project.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary
            )

            if (project.screenshots.isNotEmpty()) {
                ProjectScreenshotsRow(
                    screenshots = project.screenshots,
                    onImageClick = onImageClick
                )
            } else if (!project.localVideoPath.isNullOrBlank()) {
                VideoPreviewBanner(
                    title = project.title,
                    thumbnail = project.videoThumbnail,
                    onClick = {
                        openLocalVideoModal(
                            videoPath = project.localVideoPath,
                            title = "${project.title} — App Demo"
                        )
                    }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(OneUiShapes.Banner)
                    .background(colors.cardSurfaceElevated)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Architecture & Testing Highlights",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.cobaltSoftText
                )
                project.technicalHighlights.forEach { point ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text("•", style = MaterialTheme.typography.bodyMedium, color = colors.cobaltSoftText)
                        Text(point, style = MaterialTheme.typography.bodyMedium, color = colors.textSecondary)
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                project.tags.forEach { tag ->
                    Surface(
                        shape = OneUiShapes.Pill,
                        color = colors.chipBg,
                        border = BorderStroke(1.dp, colors.cardBorder)
                    ) {
                        Text(
                            text = tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.chipText,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Surface(
                shape = OneUiShapes.Pill,
                color = colors.cobaltPrimary,
                modifier = Modifier
                    .clip(OneUiShapes.Pill)
                    .clickable { uriHandler.openUri(project.repoUrl) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "View Source Code on GitHub",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = Color.White
                    )
                    Icon(
                        imageVector = Icons.Outlined.OpenInNew,
                        contentDescription = "Open GitHub repository",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (!project.localVideoPath.isNullOrBlank()) {
                    Surface(
                        shape = OneUiShapes.Pill,
                        color = colors.cobaltPillBg,
                        border = BorderStroke(1.dp, colors.cobaltPrimary.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .clip(OneUiShapes.Pill)
                            .clickable {
                                openLocalVideoModal(
                                    videoPath = project.localVideoPath,
                                    title = "${project.title} — App Demo"
                                )
                            }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PlayArrow,
                                contentDescription = "Play app demo video",
                                tint = colors.cobaltSoftText,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Watch App Demo",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = colors.cobaltSoftText
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VideoPreviewBanner(
    title: String,
    thumbnail: DrawableResource?,
    onClick: () -> Unit
) {
    val colors = LocalPortfolioColors.current
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()

    val scale by animateFloatAsState(
        targetValue = if (isHovered) 1.02f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
    )
    val borderColor by animateColorAsState(
        targetValue = if (isHovered) colors.cobaltPrimary else colors.cardBorder
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .hoverable(interactionSource = interactionSource)
                .clip(RoundedCornerShape(18.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(18.dp),
            color = colors.cardSurfaceElevated,
            border = BorderStroke(if (isHovered) 2.dp else 1.dp, borderColor),
            shadowElevation = if (isHovered) 14.dp else 4.dp
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                if (thumbnail != null) {
                    val painter = painterResource(thumbnail)

                    // Capa 1: Fondo difuminado llenando todo el 16:9
                    Image(
                        painter = painter,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .blur(22.dp)
                    )

                    // Oscurece ligeramente los laterales difuminados
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.35f))
                    )

                    // Capa 2: Captura nítida centrada
                    Image(
                        painter = painter,
                        contentDescription = "$title preview",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxHeight()
                    )
                }

                // Capa 3: Degradado inferior para legibilidad del texto
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.10f),
                                    Color.Black.copy(alpha = 0.25f),
                                    Color.Black.copy(alpha = 0.80f)
                                )
                            )
                        )
                )

                // Capa 4A: Botón de Play centrado con halo translúcido
                Surface(
                    shape = CircleShape,
                    color = colors.cobaltPrimary.copy(alpha = 0.28f),
                    modifier = Modifier.size(82.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Surface(
                            shape = CircleShape,
                            color = colors.cobaltPrimary,
                            shadowElevation = 10.dp,
                            modifier = Modifier.size(62.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.PlayArrow,
                                    contentDescription = "Play demo video",
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }

                // Capa 4B: Textos anclados en la parte inferior
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = "Watch Full App Demo",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Text(
                        text = "$title · MP4 Video",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.78f)
                    )
                }
            }
        }
    }
}
