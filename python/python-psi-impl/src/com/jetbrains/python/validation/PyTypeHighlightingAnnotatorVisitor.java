// Copyright 2000-2025 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
package com.jetbrains.python.validation;

import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.jetbrains.python.highlighting.PyHighlighter;
import com.jetbrains.python.psi.PyElementVisitor;
import com.jetbrains.python.psi.PyReferenceExpression;
import com.jetbrains.python.psi.types.PyClassType;
import com.jetbrains.python.psi.types.PyFunctionType;
import com.jetbrains.python.psi.types.PyModuleType;
import com.jetbrains.python.psi.types.PyType;
import org.jetbrains.annotations.NotNull;

import static com.jetbrains.python.psi.types.TypeEvalContext.codeAnalysis;

public class PyTypeHighlightingAnnotatorVisitor extends PyElementVisitor {
  private final @NotNull PyAnnotationHolder myHolder;

  public PyTypeHighlightingAnnotatorVisitor(@NotNull PyAnnotationHolder holder) { myHolder = holder; }

  @Override
  public void visitPyReferenceExpression(@NotNull PyReferenceExpression node) {
    PyType type = codeAnalysis(node.getProject(), node.getContainingFile()).getType(node);
    if (type instanceof PyClassType) {
      myHolder.addHighlightingAnnotation(node, DefaultLanguageHighlighterColors.CLASS_REFERENCE);
    }
    else if (type instanceof PyFunctionType) {
      myHolder.addHighlightingAnnotation(node, PyHighlighter.PY_FUNC_DEFINITION);
    }
    else if (type instanceof PyModuleType) {
      myHolder.addHighlightingAnnotation(node, PyHighlighter.PY_SELF_PARAMETER);
    }
  }
}
