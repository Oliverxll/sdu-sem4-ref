*This is a reference project for 4th semester Software Engineering (BSc) students at University of Southern Denmark (SDU)*

# To start a new project.

1. `mvn archetype:generate`.
2. Type `maven-archetype-quickstart`.
3. Select whichever matches `org.apache.maven.archetypes:maven-archetype-quickstart`.
4. Fill out the groupId and artifactId.\
`groupId` Sets the group ID for your project (usually your organization or domain).\
`artifactId` Sets the artifact ID (the name of your project directory and JAR).\
Example of each: `groupId: dk.sdu.se4.group1` `artifactId: my-project-name`
5. Press enter to accept default to the rest.

OR

Run the following command 
``` ps
mvn archetype:generate -DgroupId="dk.sdu.se4.groupX" -DartifactId="my-project-name" -DarchetypeArtifactId="maven-archetype-quickstart" -DarchetypeVersion="1.5" -DinteractiveMode="false"
```

6. Open the root `pom.xml` and change the `packaging` property from `jar` to `pom`

## To create new modules/components

1. Make sure your terminal is in the correct working directory (Inside the java projects folder).
2. Run the same command from starting a new project, except now the artifactId should be the name of your new module.

``` ps
mvn archetype:generate -DgroupId="dk.sdu.se4.groupX.modulename" -DartifactId="my-module-name" -DarchetypeArtifactId="maven-archetype-quickstart" -DarchetypeVersion="1.5" -DinteractiveMode="false"
```