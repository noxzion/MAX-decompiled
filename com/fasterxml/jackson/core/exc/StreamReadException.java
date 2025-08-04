package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonProcessingException;
import defpackage.i67;

/* loaded from: classes.dex */
public abstract class StreamReadException extends JsonProcessingException {
    public StreamReadException(i67 i67Var, String str) {
        super(str, i67Var == null ? null : i67Var.o(), null);
    }
}
