package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public final class wy9 extends ContextWrapper {
    public final /* synthetic */ OneMeApplication a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy9(Context context, OneMeApplication oneMeApplication) {
        super(context);
        this.a = oneMeApplication;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return this.a;
    }
}
