package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes2.dex */
public final class ltf extends ContextWrapper implements qa3 {
    public final ktf a;
    public final /* synthetic */ mtf b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltf(mtf mtfVar, Context context) {
        super(context);
        this.b = mtfVar;
        this.a = new ktf(mtfVar, mtfVar.a.getApplicationContext());
    }

    @Override // defpackage.qa3
    public final sa3 a() {
        return ((qa3) this.b.a.getApplicationContext()).a();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return this.a;
    }
}
