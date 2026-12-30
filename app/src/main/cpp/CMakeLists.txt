# Modificado para o Umi (Edward41666), 2026. Baseado no Animetail (Apache-2.0).
cmake_minimum_required(VERSION 3.22)
project("umi_native")

add_library(animetail_lua SHARED custom_button_lua.cpp)
target_link_libraries(animetail_lua dl)
target_compile_features(animetail_lua PRIVATE cxx_std_17)
