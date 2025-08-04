package ru.ok.android.externcalls.sdk.id;

import defpackage.y41;

/* loaded from: classes2.dex */
public class CallExternalIdConverter {
    private CallExternalIdConverter() {
    }

    public static ParticipantId convert(y41 y41Var) {
        if (y41Var == null) {
            return null;
        }
        return new ParticipantId(y41Var.a, y41Var.b == 3, y41Var.c);
    }
}
