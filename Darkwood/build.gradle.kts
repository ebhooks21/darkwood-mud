plugins {
	id("java")
}

group = "com.ericbhooks"
version = "1.0-SNAPSHOT"

repositories {
	mavenCentral()
}

dependencies {
	implementation("com.googlecode.lanterna:lanterna:3.1.5")
	testImplementation(platform("org.junit:junit-bom:6.0.0"))
	testImplementation("org.junit.jupiter:junit-jupiter")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
	useJUnitPlatform()
}

tasks.register<Sync>("copyDependencies") {
	from(configurations.runtimeClasspath)
	into(layout.buildDirectory.dir("dependencies"))
}

tasks.register<Jar>("fatJar") {
	archiveClassifier.set("all")
	duplicatesStrategy = DuplicatesStrategy.EXCLUDE

	manifest {
		attributes["Main-Class"] = "com.ericbhooks.darkwood.Main"
	}

	// Include compiled project classes
	from(sourceSets.main.get().output)

	// Unpack and include all runtime dependencies
	dependsOn(configurations.runtimeClasspath)
	from({
		configurations.runtimeClasspath.get()
			.filter { it.name.endsWith("jar") }
			.map { zipTree(it) }
	})

	// Exclude signature files from signed dependencies to prevent SecurityException
	exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA")
}