package ru.ok.tamtam.errors;

import defpackage.uae;

/* loaded from: classes2.dex */
public class TamErrorException extends Exception {
    public final uae a;

    public TamErrorException(uae uaeVar) {
        super(uaeVar.b);
        this.a = uaeVar;
    }
}
