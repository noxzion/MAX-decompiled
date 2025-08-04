package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public final class wzf extends z59 {
    public final Context b;
    public final /* synthetic */ ma6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wzf(ma6 ma6Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 2);
        this.c = ma6Var;
        this.b = context.getApplicationContext();
    }

    @Override // defpackage.z59, android.os.Handler
    public final void handleMessage(Message message) throws Resources.NotFoundException {
        if (message.what != 1) {
            return;
        }
        int i = na6.a;
        ma6 ma6Var = this.c;
        Context context = this.b;
        int iB = ma6Var.b(context, i);
        int i2 = xa6.e;
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = ma6Var.a(iB, context, "n");
            ma6Var.f(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, 201326592));
        }
    }
}
