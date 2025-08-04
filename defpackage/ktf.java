package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes2.dex */
public final class ktf extends ContextWrapper implements qa3 {
    public final /* synthetic */ mtf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ktf(mtf mtfVar, Context context) {
        super(context);
        this.a = mtfVar;
    }

    @Override // defpackage.qa3
    public final sa3 a() {
        return ((qa3) this.a.a.getApplicationContext()).a();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean isDeviceProtectedStorage() {
        return false;
    }
}
