package com.example.knife.parser;

import com.example.knife.model.Knife;

import java.nio.file.Path;

public interface KnifeParser {
    Knife parse(Path xmlPath) throws Exception;
}
