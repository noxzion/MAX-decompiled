package defpackage;

import android.content.res.Configuration;
import kotlin.coroutines.Continuation;
import one.me.android.OneMeApplication;

/* loaded from: classes.dex */
public final class ty9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OneMeApplication Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty9(OneMeApplication oneMeApplication, Continuation continuation) {
        super(2, continuation);
        this.Y = oneMeApplication;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ty9 ty9Var = (ty9) n((yq4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ty9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ty9 ty9Var = new ty9(this.Y, continuation);
        ty9Var.X = obj;
        return ty9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        udd.q("OneMeDynamicFont", "change dynamic font to " + ((yq4) this.X).ordinal());
        OneMeApplication oneMeApplication = this.Y;
        Configuration configuration = new Configuration(oneMeApplication.getResources().getConfiguration());
        int iFloatToRawIntBits = Float.floatToRawIntBits(configuration.fontScale);
        kxb.a.getClass();
        configuration.fontScale = Float.intBitsToFloat(iFloatToRawIntBits + (kxb.b.b() ? -1 : 1));
        oneMeApplication.getResources().updateConfiguration(configuration, oneMeApplication.getResources().getDisplayMetrics());
        oneMeApplication.onConfigurationChanged(configuration);
        return jue.a;
    }
}
