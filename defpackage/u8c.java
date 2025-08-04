package defpackage;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class u8c {
    public final String a;
    public final CharSequence b;
    public final CharSequence[] c;
    public final boolean d;
    public final int e;
    public final Bundle f;
    public final Set g;

    public u8c(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = charSequence;
        this.c = charSequenceArr;
        this.d = z;
        this.e = i;
        this.f = bundle;
        this.g = hashSet;
        if (i == 2 && !z) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(u8c u8cVar) {
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(u8cVar.a).setLabel(u8cVar.b).setChoices(u8cVar.c).setAllowFreeFormInput(u8cVar.d).addExtras(u8cVar.f);
        Set set = u8cVar.g;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                s8c.d(builderAddExtras, (String) it.next(), true);
            }
        }
        t8c.b(builderAddExtras, u8cVar.e);
        return builderAddExtras.build();
    }
}
