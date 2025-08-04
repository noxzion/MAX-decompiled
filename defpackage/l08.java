package defpackage;

import kotlin.NoWhenBranchMatchedException;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class l08 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaBarWidget b;

    public /* synthetic */ l08(MediaBarWidget mediaBarWidget, int i) {
        this.a = i;
        this.b = mediaBarWidget;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Object value;
        qz qzVar;
        jue jueVar = jue.a;
        MediaBarWidget mediaBarWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MediaBarWidget.h1;
                grd grdVar = mediaBarWidget.A0().w0;
                do {
                    value = grdVar.getValue();
                    int iOrdinal = ((qz) value).ordinal();
                    if (iOrdinal == 0) {
                        qzVar = qz.b;
                    } else {
                        if (iOrdinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        qzVar = qz.a;
                    }
                } while (!grdVar.b(value, qzVar));
                return jueVar;
            case 1:
                mediaBarWidget.X.f.k = (CharSequence) obj;
                return jueVar;
            default:
                k77[] k77VarArr2 = MediaBarWidget.h1;
                mediaBarWidget.w0().j(true);
                return jueVar;
        }
    }
}
