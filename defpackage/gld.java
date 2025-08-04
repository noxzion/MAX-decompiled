package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class gld extends hld {
    public static gld a(String str, Context context, ild[] ildVarArr) {
        StringBuilder sbM = hr1.m("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i = 0; i < ildVarArr.length; i++) {
            sbM.append("\n\t\tSoSource ");
            sbM.append(i);
            sbM.append(": ");
            sbM.append(ildVarArr[i].toString());
        }
        if (context != null) {
            sbM.append("\n\tNative lib dir: ");
            sbM.append(context.getApplicationInfo().nativeLibraryDir);
            sbM.append("\n");
        }
        return new gld(str, sbM.toString());
    }
}
