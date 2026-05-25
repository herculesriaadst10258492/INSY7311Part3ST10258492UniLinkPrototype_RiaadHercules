package com.example.unilinkprototype

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileImage() {
    Image(
        painter = painterResource(id = R.drawable.riaad_profile),
        contentDescription = "Profile photo of Riaad Hercules",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .height(64.dp)
            .width(64.dp)
            .clip(RoundedCornerShape(18.dp))
    )
}

@Composable
fun HomeScreen() {
    ScreenContainer {
        TopHeader(
            title = "Hi Riaad 👋",
            subtitle = "Ready to lock in?"
        )

        MoodCheckInCard()

        StudyStreakCard()

        WeeklyGoalsCard()

        SectionLabel("Next Up")

        NextUpCard()

        SectionLabel("Quick Access")

        QuickAccessCard(
            icon = "∞",
            title = "Student Links",
            subtitle = "Connect with peers in your modules",
            iconBackground = SoftSky
        )

        QuickAccessCard(
            icon = "▣",
            title = "Study Sessions",
            subtitle = "Join collaborative study groups",
            iconBackground = SoftBlue
        )

        QuickAccessCard(
            icon = "⌖",
            title = "Study Spaces",
            subtitle = "Find available rooms on campus",
            iconBackground = SoftGreen
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun MoodCheckInCard() {
    UniCard(
        modifier = Modifier.padding(bottom = 14.dp),
        backgroundColor = Color(0xFFF5EAFE)
    ) {
        Column {
            Text(
                text = "How are you feeling?",
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MoodOption("😊", Modifier.weight(1f))
                MoodOption("🙂", Modifier.weight(1f))
                MoodOption("😴", Modifier.weight(1f))
                MoodOption("😟", Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun MoodOption(emoji: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.height(50.dp),
        shape = RoundedCornerShape(14.dp),
        color = Color.White
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = emoji,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun StudyStreakCard() {
    UniCard(modifier = Modifier.padding(bottom = 14.dp)) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Study Streak",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    text = "🔥",
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = "4",
                    color = TextPrimary,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "days in a row",
                    color = TextSecondary,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 7.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(4) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .background(Color(0xFF7C3AED), RoundedCornerShape(50))
                    )
                }

                repeat(3) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .background(Disabled, RoundedCornerShape(50))
                    )
                }
            }
        }
    }
}

@Composable
fun WeeklyGoalsCard() {
    UniCard(modifier = Modifier.padding(bottom = 14.dp)) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "◎",
                    color = Color(0xFF7C3AED),
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "This Week's Goals",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            GoalProgressRow(
                title = "Complete 3 study sessions",
                count = "2/3",
                progress = 0.67f
            )

            Spacer(modifier = Modifier.height(12.dp))

            GoalProgressRow(
                title = "Link up with 2 study partners",
                count = "1/2",
                progress = 0.50f
            )
        }
    }
}

@Composable
fun GoalProgressRow(title: String, count: String, progress: Float) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 13.sp
            )

            Text(
                text = count,
                color = Color(0xFF7C3AED),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(7.dp))

        ProgressLine(progress = progress, color = Color(0xFF7C3AED))
    }
}

@Composable
fun NextUpCard() {
    UniCard(backgroundColor = Indigo) {
        Column {
            Text(
                text = "Today · 3:00 PM – 5:00 PM",
                color = Color(0xFFDCE6FF),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Information Systems 3A Revision",
                color = Color.White,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "Seminar Room 10 · Library & Learning Commons",
                color = Color(0xFFDCE6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "5/8 students",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White
                ) {
                    Text(
                        text = "View",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        color = Indigo,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun QuickAccessCard(
    icon: String,
    title: String,
    subtitle: String,
    iconBackground: Color
) {
    UniCard(modifier = Modifier.padding(bottom = 12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier
                    .height(46.dp)
                    .width(46.dp),
                shape = RoundedCornerShape(16.dp),
                color = iconBackground
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = icon,
                        color = Indigo,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary
                )

                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = TextSecondary
                )
            }

            Text(
                text = "→",
                fontSize = 24.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
fun LinksScreen() {
    ScreenContainer {
        TopHeader(
            title = "Student Links",
            subtitle = "Suggested peers based on your degree, modules and interests"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Pill("Suggested", Color.White, TextPrimary, Modifier.weight(1f))
            Pill("Requests", Disabled, TextSecondary, Modifier.weight(1f))
            Pill("Connections", Disabled, TextSecondary, Modifier.weight(1f))
        }

        SectionLabel("Suggested for You")

        StudentMatchCard(
            initials = "KT",
            name = "Kezy Thompson",
            details = "BCAD · ICT Department",
            match = "96%",
            mood = "Mood: Focused 😊",
            tags = listOf("Information Systems 3A", "Gaming", "Music"),
            showEncourage = false
        )

        StudentMatchCard(
            initials = "LD",
            name = "Luke De Villiers",
            details = "BCAD · Year 3",
            match = "92%",
            mood = "Mood: Tired 😴",
            tags = listOf("Programming 3A", "Video Games", "C++"),
            showEncourage = true
        )

        StudentMatchCard(
            initials = "KW",
            name = "Kyle Williams",
            details = "ICT · Final Year",
            match = "89%",
            mood = "Mood: Motivated 🙂",
            tags = listOf("Programming 3C", "Coding", "Group study"),
            showEncourage = false
        )

        StudentMatchCard(
            initials = "TF",
            name = "Tre Frost",
            details = "BCAD · ICT Department",
            match = "86%",
            mood = "Mood: Stressed 😟",
            tags = listOf("Information Systems 3A", "Databases", "UX"),
            showEncourage = true
        )

        StudentMatchCard(
            initials = "JB",
            name = "Jordan Bennett",
            details = "BCAD · Year 3",
            match = "82%",
            mood = "Mood: Creative 😊",
            tags = listOf("Research ICT", "Music", "Study partner"),
            showEncourage = false
        )

        SectionLabel("Pending Requests")

        RequestRow(
            initials = "TD",
            name = "Taariq Davids",
            subtitle = "Shared interests: Gaming and Programming 3A"
        )

        RequestRow(
            initials = "AH",
            name = "Aliyah Hercules",
            subtitle = "Shared module: Information Systems 3A"
        )

        SectionLabel("My Connections")

        ConnectionRow("LH", "Laiken Hercules", "Online", Success)
        ConnectionRow("TS", "Travis Scott", "Studying", Warning)
        ConnectionRow("MJ", "Michael Jordan", "Offline", TextSecondary)

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun StudentMatchCard(
    initials: String,
    name: String,
    details: String,
    match: String,
    mood: String,
    tags: List<String>,
    showEncourage: Boolean
) {
    UniCard(modifier = Modifier.padding(bottom = 14.dp)) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Avatar(initials)

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = name,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = TextPrimary
                    )

                    Text(
                        text = details,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = mood,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }

                Pill(match, SoftGreen, Success)
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(tags) { tag ->
                    Pill(
                        text = tag,
                        background = if (tag.contains("3A")) SoftBlue else Disabled,
                        foreground = if (tag.contains("3A")) Indigo else TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton("Link Up", Modifier.weight(1f))
                SecondaryButton("View Profile", Modifier.weight(1f))
            }

            if (showEncourage) {
                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFF6E2),
                        contentColor = Indigo
                    ),
                    border = BorderStroke(1.dp, SoftYellow)
                ) {
                    Text(
                        text = "Send Encouragement",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun RequestRow(initials: String, name: String, subtitle: String) {
    UniCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(initials)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(subtitle, fontSize = 12.sp, color = TextSecondary)
            }

            Pill("Accept", SoftGreen, Success)
        }
    }
}

@Composable
fun ConnectionRow(initials: String, name: String, status: String, statusColor: Color) {
    UniCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(initials)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text("● $status", fontSize = 12.sp, color = statusColor)
            }

            Pill("Message", SoftBlue, Indigo)
        }
    }
}

@Composable
fun SessionsScreen() {
    ScreenContainer {
        TopHeader(
            title = "Study Sessions",
            subtitle = "Join collaborative study groups"
        )

        PrimaryButton("+  Create New Session", Modifier.fillMaxWidth())

        SectionLabel("Available Sessions")

        SessionCard(
            module = "INSY 3A",
            status = "Open",
            title = "Information Systems 3A Revision",
            time = "Today · 3:00 PM – 5:00 PM",
            location = "Seminar Room 10 · Library & Learning Commons",
            people = "5/8 students",
            tags = listOf("Database Models", "ERDs", "Normalization"),
            progress = 0.62f,
            buttonText = "Join Session",
            buttonBackground = Indigo,
            buttonForeground = Color.White,
            feedbackMessage = null
        )

        SessionCard(
            module = "PROG 3A",
            status = "Joined",
            title = "Programming 3A Debug Session",
            time = "Tomorrow · 10:00 AM – 12:00 PM",
            location = "PC Lab 9",
            people = "3/6 students",
            tags = listOf("C++", "Debugging", "Code Review"),
            progress = 0.50f,
            buttonText = "You've Joined",
            buttonBackground = SoftGreen,
            buttonForeground = Success,
            feedbackMessage = "You are registered for this session."
        )

        SessionCard(
            module = "RES ICT",
            status = "Full",
            title = "Research Paradigms Discussion",
            time = "Thursday · 2:00 PM – 3:30 PM",
            location = "Group Room 4 · Library & Learning Commons",
            people = "6/6 students",
            tags = listOf("Research Paradigms", "Discussion", "Preparation"),
            progress = 1f,
            buttonText = "Session Full",
            buttonBackground = Disabled,
            buttonForeground = TextSecondary,
            feedbackMessage = null
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun SessionCard(
    module: String,
    status: String,
    title: String,
    time: String,
    location: String,
    people: String,
    tags: List<String>,
    progress: Float,
    buttonText: String,
    buttonBackground: Color,
    buttonForeground: Color,
    feedbackMessage: String?
) {
    UniCard(modifier = Modifier.padding(bottom = 14.dp)) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Pill(module, SoftBlue, Indigo)

                Pill(
                    status,
                    when (status) {
                        "Joined" -> SoftGreen
                        "Full" -> Disabled
                        else -> SoftSky
                    },
                    when (status) {
                        "Joined" -> Success
                        "Full" -> TextSecondary
                        else -> Indigo
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(time, fontSize = 13.sp, color = TextSecondary)
            Text(location, fontSize = 13.sp, color = TextSecondary)
            Text(people, fontSize = 13.sp, color = TextSecondary)

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(tags) { tag ->
                    Pill(tag, Disabled, TextPrimary)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            ProgressLine(progress = progress)
            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonBackground,
                    contentColor = buttonForeground
                )
            ) {
                Text(buttonText, fontWeight = FontWeight.Bold)
            }

            if (feedbackMessage != null) {
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = feedbackMessage,
                    color = Success,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun SpacesScreen() {
    ScreenContainer {
        TopHeader(
            title = "Study Spaces",
            subtitle = "Find available rooms and campus study areas"
        )

        SectionLabel("Available Now")

        SpaceCard(
            name = "Seminar Room 10",
            place = "Library & Learning Commons",
            status = "Available",
            statusBg = SoftGreen,
            statusColor = Success,
            capacity = "8/30",
            availability = "Open 24/7",
            noise = "Silent",
            wifi = "Excellent",
            outlets = "Available",
            bestFor = "Silent Study",
            tags = listOf("Power outlets available", "Silent Study"),
            progress = 0.27f,
            progressColor = Success,
            button = "Book this Space",
            buttonBg = Indigo,
            buttonFg = Color.White
        )

        SpaceCard(
            name = "Library & Learning Commons",
            place = "Campus Library",
            status = "Limited",
            statusBg = SoftYellow,
            statusColor = Warning,
            capacity = "7/12",
            availability = "Booked 5:00 PM",
            noise = "Moderate",
            wifi = "Excellent",
            outlets = "Limited",
            bestFor = "Group Study",
            tags = listOf("Limited outlets", "Group Study"),
            progress = 0.75f,
            progressColor = Warning,
            button = "Book this Space",
            buttonBg = Indigo,
            buttonFg = Color.White
        )

        SpaceCard(
            name = "PC Lab 9",
            place = "Computer Lab",
            status = "Full",
            statusBg = Disabled,
            statusColor = TextSecondary,
            capacity = "6/6",
            availability = "Free 4:30 PM",
            noise = "Discussion",
            wifi = "Good",
            outlets = "Available",
            bestFor = "Programming",
            tags = listOf("Power outlets available", "Computers"),
            progress = 1f,
            progressColor = TextSecondary,
            button = "Notify When Free",
            buttonBg = Disabled,
            buttonFg = TextSecondary
        )

        SpaceCard(
            name = "Flava Cafe",
            place = "Campus Cafe Study Area",
            status = "Available",
            statusBg = SoftGreen,
            statusColor = Success,
            capacity = "10/25",
            availability = "Open until 18:00",
            noise = "Social",
            wifi = "Good",
            outlets = "Limited",
            bestFor = "Casual Study",
            tags = listOf("Limited outlets", "Food nearby"),
            progress = 0.40f,
            progressColor = Success,
            button = "Book this Space",
            buttonBg = Indigo,
            buttonFg = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun SpaceCard(
    name: String,
    place: String,
    status: String,
    statusBg: Color,
    statusColor: Color,
    capacity: String,
    availability: String,
    noise: String,
    wifi: String,
    outlets: String,
    bestFor: String,
    tags: List<String>,
    progress: Float,
    progressColor: Color,
    button: String,
    buttonBg: Color,
    buttonFg: Color
) {
    UniCard(modifier = Modifier.padding(bottom = 14.dp)) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = name,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = TextPrimary
                    )

                    Text(
                        text = place,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }

                Pill(status, statusBg, statusColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row {
                InfoBlock("CAPACITY", capacity, Modifier.weight(1f))
                InfoBlock("AVAILABILITY", availability, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                InfoBlock("NOISE", noise, Modifier.weight(1f))
                InfoBlock("WI-FI", wifi, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                InfoBlock("OUTLETS", outlets, Modifier.weight(1f))
                InfoBlock("BEST FOR", bestFor, Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(tags) { tag ->
                    Pill(
                        text = tag,
                        background = if (tag.contains("outlets", ignoreCase = true)) SoftGreen else Disabled,
                        foreground = if (tag.contains("outlets", ignoreCase = true)) Success else TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            ProgressLine(progress = progress, color = progressColor)
            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {},
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonBg,
                        contentColor = buttonFg
                    )
                ) {
                    Text(button, fontWeight = FontWeight.Bold)
                }

                SecondaryButton("Details", Modifier.width(96.dp))
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    ScreenContainer {
        TopHeader(
            title = "My Profile",
            subtitle = "Student information and preferences"
        )

        UniCard(backgroundColor = Color(0xFF40539D)) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ProfileImage()

                    Spacer(modifier = Modifier.width(14.dp))

                    Column {
                        Text(
                            text = "Riaad Hercules",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Text(
                            text = "Student Number · ST10258492",
                            color = Color(0xFFE8ECFF),
                            fontSize = 12.sp
                        )

                        Text(
                            text = "BCAD · Year 3",
                            color = Color(0xFFE8ECFF),
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White
                ) {
                    Text(
                        text = "Edit Profile",
                        modifier = Modifier.padding(vertical = 13.dp),
                        color = Indigo,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        SectionLabel("Academic Information")

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ProfileStat("PROGRAM", "BCAD", Modifier.weight(1f))
            ProfileStat("YEAR", "3", Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ProfileStat("FACULTY", "ICT", Modifier.weight(1f))
            ProfileStat("STATUS", "Final Year", Modifier.weight(1f))
        }

        SectionLabel("Current Modules")

        ModuleRow("INSY 3A", "Information Systems 3A", "Mon, Wed · 2:00 PM")
        ModuleRow("PROG 3C", "Programming 3C", "Tue, Thu · 10:00 AM")
        ModuleRow("PROG 3A", "Programming 3A", "Wed, Fri · 1:00 PM")
        ModuleRow("RES ICT", "Introduction to Research for ICT", "Mon, Tue · 9:00 AM")

        SectionLabel("Interests and Skills")

        UniCard {
            Column {
                Text("Interests", fontSize = 12.sp, color = TextSecondary)

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Pill("Coding", SoftSky, Indigo)
                    Pill("Video Games", SoftSky, Indigo)
                    Pill("Music", SoftSky, Indigo)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("Programming Languages", fontSize = 12.sp, color = TextSecondary)

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Pill("C++")
                    Pill("C#")
                    Pill("JavaScript")
                    Pill("Python")
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        GamifiedAchievementsCard()

        SectionLabel("Settings")

        SettingsRow("Notification Preferences")
        SettingsRow("Privacy Settings")
        SettingsRow("Account Settings")
        SettingsRow("Help and Support")

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun GamifiedAchievementsCard() {
    UniCard(backgroundColor = Color(0xFFFFF6E2)) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🏆", fontSize = 24.sp)

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "My Achievements",
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Text(
                        text = "8 badges · 12 study sessions completed",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }

                Text("›", fontSize = 26.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Badge progress",
                    fontSize = 12.sp,
                    color = TextSecondary
                )

                Text(
                    text = "8/10",
                    fontSize = 12.sp,
                    color = Indigo,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            ProgressLine(progress = 0.80f, color = Color(0xFF7C3AED))

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Study Starter", "Session Regular", "Link Builder")) { badge ->
                    Pill(
                        text = badge,
                        background = Color(0xFFFFE9B8),
                        foreground = Indigo
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileStat(label: String, value: String, modifier: Modifier = Modifier) {
    UniCard(modifier = modifier) {
        Column {
            Text(
                text = label,
                fontSize = 10.sp,
                color = TextSecondary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                fontSize = 16.sp,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ModuleRow(code: String, title: String, time: String) {
    UniCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Pill(code, SoftBlue, Indigo)

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = time,
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun SettingsRow(text: String) {
    UniCard(modifier = Modifier.padding(bottom = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("○", color = TextSecondary, fontSize = 18.sp)

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = text,
                modifier = Modifier.weight(1f),
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )

            Text("›", fontSize = 24.sp, color = TextSecondary)
        }
    }
}