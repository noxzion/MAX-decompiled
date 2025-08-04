package defpackage;

import android.opengl.EGLDisplay;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class mc4 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mc4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.i4f
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ((CountDownLatch) this.b).countDown();
                return;
            case 1:
                ((tg5) this.b).flush();
                return;
            case 2:
                rc4 rc4Var = (rc4) this.b;
                EGLDisplay eGLDisplay = rc4Var.c;
                h96 h96Var = rc4Var.b;
                try {
                    try {
                        rc4Var.d.a();
                        i = 0;
                    } catch (Exception e) {
                        ez3.B("Error releasing shader program", e);
                    }
                    while (true) {
                        ArrayList arrayList = rc4Var.j;
                        if (i >= arrayList.size()) {
                            rc4Var.i.release();
                            try {
                                h96Var.v(eGLDisplay);
                                return;
                            } catch (GlUtil$GlException e2) {
                                ez3.B("Error releasing GL objects", e2);
                                return;
                            }
                        }
                        ((o96) arrayList.get(i)).release();
                        i++;
                    }
                } catch (Throwable th) {
                    try {
                        h96Var.v(eGLDisplay);
                    } catch (GlUtil$GlException e3) {
                        ez3.B("Error releasing GL objects", e3);
                    }
                    throw th;
                }
            case 3:
                ope opeVar = ((xee) this.b).o;
                opeVar.getClass();
                opeVar.S();
                b24.a();
                return;
            case 4:
                ((ope) this.b).i();
                return;
            default:
                ((v2) this.b).h();
                return;
        }
    }
}
