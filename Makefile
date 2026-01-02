# Ensimag 2A POO - TP 2018/19
# ============================
# Makefile pour compiler et exécuter les tests liés au projet.
# ============================

# Répertoires
SRC_DIR = src
BIN_DIR = bin
LIB_DIR = lib
LIBS = $(LIB_DIR)/gui.jar

# Options de compilation
JAVAC = javac
JAVA = java
JFLAGS = -d $(BIN_DIR) -classpath $(LIBS) -sourcepath .

# Tests disponibles
TEST_FILES = \
	src/test/TestSimulateur.java \
	src/test/TestDeplacementRobot.java \
	src/test/TestChefPompier.java

# Cibles principales
all: tests

tests: testsimulateur testdeplacement testchefpompier

# Compilation des tests
testsimulateur:
	$(JAVAC) $(JFLAGS) $(SRC_DIR)/test/TestSimulateur.java

testdeplacement:
	$(JAVAC) $(JFLAGS) $(SRC_DIR)/test/TestDeplacementRobot.java

testchefpompier:
	$(JAVAC) $(JFLAGS) $(SRC_DIR)/test/TestChefPompier.java

# Exécution des tests spécifiques
run-simulateur:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestSimulateur

run-deplacement:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestDeplacementRobot

run-chefpompier:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestChefPompier

# Exécution des tests ChefPompier avec cartes
run-madness:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestChefPompier Cartes/Madness.map

run-hell:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestChefPompier Cartes/Hell.map

run-simple:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestChefPompier Cartes/Simple.map

run-death:
	$(JAVA) -classpath $(BIN_DIR):$(LIBS) src/test/TestChefPompier Cartes/Death.map

# Nettoyage
clean:
	rm -rf $(BIN_DIR)/*

# Infos
.PHONY: all tests clean run-simulateur run-deplacement run-chefpompier run-madness run-hell run-simple run-death
