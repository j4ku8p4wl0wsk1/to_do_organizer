@echo off
cd /d "C:\to_do_organizer\src\main\java"
start "" javaw --enable-native-access=javafx.graphics --module-path "C:\javafx\lib" --add-modules javafx.controls pl.app.todo.gui.OknoGlowneFX
exit