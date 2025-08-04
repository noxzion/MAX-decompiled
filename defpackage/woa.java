package defpackage;

import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class woa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xoa b;

    public /* synthetic */ woa(xoa xoaVar, int i) {
        this.a = i;
        this.b = xoaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xoa xoaVar = this.b;
        switch (this.a) {
            case 0:
                xoaVar.d();
                break;
            default:
                xoaVar.getClass();
                try {
                    xoaVar.d();
                    break;
                } catch (Exception e) {
                    udd.s("xoa", "syncInternal: exception", e);
                    ((r4a) xoaVar.h).c(new HandledException(e), true);
                }
        }
    }
}
