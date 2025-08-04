package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import defpackage.a90;
import defpackage.dw3;
import defpackage.lx1;
import defpackage.qre;

@Keep
/* loaded from: classes.dex */
public class CctBackendFactory {
    public qre create(dw3 dw3Var) {
        Context context = ((a90) dw3Var).a;
        a90 a90Var = (a90) dw3Var;
        return new lx1(context, a90Var.b, a90Var.c);
    }
}
