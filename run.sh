#!/bin/bash

# Jalankan dengan argumen "oop" untuk mode menu interaktif:  ./run.sh oop
# Default (tanpa argumen) menjalankan PlaylistRekursif (Tugas Kelompok ke-3)

mkdir -p out

javac -d out $(find src -name "*.java")

if [ $? -eq 0 ]; then
    if [ "$1" = "oop" ]; then
        java -cp out PlaylistOOP
    else
        java -cp out PlaylistRekursif
    fi
else
    echo "Kompilasi gagal"
fi
