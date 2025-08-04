package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class u7c {
    public final /* synthetic */ v7c a;

    public u7c(v7c v7cVar) {
        this.a = v7cVar;
    }

    public final void a(Bundle bundle) {
        String string = bundle.getString("groupableTitle");
        v7c v7cVar = this.a;
        v7cVar.g = string;
        v7cVar.h = bundle.getString("transferableTitle");
    }
}
