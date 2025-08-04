package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sharedata.ShareDataPickerScreen;

/* loaded from: classes2.dex */
public final class hbd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ShareDataPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hbd(ShareDataPickerScreen shareDataPickerScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = shareDataPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hbd hbdVar = (hbd) n((abd) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hbdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hbd hbdVar = new hbd(this.Y, continuation);
        hbdVar.X = obj;
        return hbdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (hhd.f((abd) this.X, abd.a)) {
            ShareDataPickerScreen shareDataPickerScreen = this.Y;
            String string = shareDataPickerScreen.getArgs().getString("tag");
            if (string != null) {
                Object objG = shareDataPickerScreen.getRouter().g(string);
                if ((objG instanceof jbd ? (jbd) objG : null) != null) {
                    kdb.c.f2();
                }
            }
            vad.c.P1().d();
        }
        return jue.a;
    }
}
