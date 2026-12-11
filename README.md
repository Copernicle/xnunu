# XaeroNuhUhNuhUh
"xnunu"

[![License](https://img.shields.io/badge/License-GPL%203.0-red?style=flat-square)](https://raw.githubusercontent.com/spzla/ChatFilters/refs/heads/dev/LICENSE.txt)
![Environment](https://img.shields.io/badge/Environment-client-blue?style=flat-square)

A simple mod that blocks messages from XaeroNuhUh that instruct Xaero's Minimap and Xaero's Worldmap. Return the freedom of choice to individuals!  
The code is based on [Chat Filters](https://modrinth.com/mod/chatfilters) by [spzla](https://github.com/spzla), which uses the GPL 3.0 license. Thank you so much!  

This mod is not affiliated with any of Xaero's mods, the XaeroNuhUh project, or Chat Filters.  
This mod works client side via chat filtering.

### Current Dependencies:
- [Fabric API](https://github.com/FabricMC/fabric-api)

### Changed Files:
In accordance with the GPL, here is a list of files that were modified or removed according to a `git diff --stat` output. Additionally, others were added. This is because a complete refactoring to io.github.copernicle and xnunu/XaeroNuhUhNuhUh was implemented.  
  
README.md
build.gradle
gradle.properties
gradlew
src/client/java/dev/spzla/chatfilters/client/ChatFiltersClient.java
src/client/java/dev/spzla/chatfilters/client/FilterMode.java
.../java/dev/spzla/chatfilters/client/config/ChatFiltersConfig.java
src/client/resources/chatfilters.client.mixins.json
src/main/java/dev/spzla/chatfilters/ChatFilters.java
src/main/resources/assets/chatfilters/icon.png
src/main/resources/assets/chatfilters/lang/en_us.json
src/main/resources/chatfilters.mixins.json
src/main/resources/fabric.mod.json

### Basic Build Instructions:
1. `cd` into cloned directory.
2. Set Java environment. `export JAVA_HOME=/usr/lib/jvm/java-25-openjdk`
3. Build. `./gradlew build` (ensure proper file permissions are set)
