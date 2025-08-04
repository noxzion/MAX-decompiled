package defpackage;

import android.content.Context;
import android.os.Trace;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class f11 extends FrameLayout {
    public final k3b a;
    public final t97 b;

    public f11(Context context) {
        super(context, null, 0);
        k3b k3bVar = new k3b(context);
        this.a = k3bVar;
        this.b = ez3.O(3, new c6(17, this));
        addView(k3bVar, -1, -1);
        e11 cameraPreviewController = getCameraPreviewController();
        cameraPreviewController.getClass();
        e4b e4bVar = e4b.f;
        oy1 oy1VarM = x87.M(context);
        oy1VarM.c(new c(cameraPreviewController, 14, oy1VarM), kq3.a(context));
    }

    private final e11 getCameraPreviewController() {
        return (e11) this.b.getValue();
    }

    public final void a(boolean z, boolean z2) {
        int i = 0;
        if (hhd.f(null, Boolean.valueOf(z)) && hhd.f(null, Boolean.valueOf(z2))) {
            return;
        }
        if (!z) {
            e4b e4bVar = getCameraPreviewController().b;
            if (e4bVar != null) {
                e4bVar.f();
                return;
            }
            return;
        }
        e11 cameraPreviewController = getCameraPreviewController();
        e4b e4bVar2 = cameraPreviewController.b;
        if (e4bVar2 == null) {
            return;
        }
        if (e4bVar2 != null) {
            e4bVar2.f();
        }
        int i2 = !z2 ? 1 : 0;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e07.p("The specified lens facing is invalid.", i2 != -1);
        linkedHashSet.add(new db7(i2));
        wu1 wu1Var = new wu1(linkedHashSet);
        b3b b3bVarB = new hp6(2).b();
        b3bVarB.G(this.a.getSurfaceProvider());
        nc7 nc7Var = cameraPreviewController.a;
        mye[] myeVarArr = {b3bVarB};
        Trace.beginSection(am7.C("CX:bindToLifecycle"));
        try {
            hv1 hv1Var = e4bVar2.d;
            if (hv1Var != null) {
                zd2 zd2Var = hv1Var.f;
                if (zd2Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                i = ((ope) zd2Var.c).b;
            }
            if (i == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            e4b.b(e4bVar2, 1);
            e4bVar2.d(nc7Var, wu1Var, null, hw4.a, (mye[]) Arrays.copyOf(myeVarArr, 1));
        } finally {
            Trace.endSection();
        }
    }
}
