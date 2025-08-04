package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;
import ru.ok.android.externcalls.sdk.ui.TextureViewRenderer;
import ru.ok.android.webrtc.protocol.screenshare.send.impl.ScreenShareException;

/* loaded from: classes.dex */
public final /* synthetic */ class as0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object o;

    public /* synthetic */ as0(Object obj, int i, int i2, int i3) {
        this.a = i3;
        this.o = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        e13 e13Var;
        boolean z;
        switch (this.a) {
            case 0:
                cs0 cs0Var = (cs0) this.o;
                int i = this.b;
                int i2 = this.c;
                while (true) {
                    int i3 = cs0Var.j;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    ii5 ii5Var = cs0Var.i;
                    int i4 = cs0Var.e;
                    ii5Var.getClass();
                    fz6 fz6VarS = gwf.S(0, i4);
                    ArrayList arrayList = new ArrayList(q23.H(fz6VarS, 10));
                    Iterator it = fz6VarS.iterator();
                    while (((ez6) it).c) {
                        arrayList.add(Integer.valueOf(ii5Var.a(((ez6) it).a() + i3)));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (cs0Var.l.contains(Integer.valueOf(((Number) next).intValue()))) {
                            arrayList2.add(next);
                        }
                    }
                    Set setW0 = o23.w0(arrayList2);
                    ArrayDeque arrayDeque = new ArrayDeque(z3d.F(setW0, cs0Var.f.keySet()));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        int iIntValue2 = ((Number) it3.next()).intValue();
                        if (cs0Var.f.get(Integer.valueOf(iIntValue2)) == null) {
                            int i5 = cs0Var.j;
                            if (i5 == -1 || setW0.contains(Integer.valueOf(i5))) {
                                Integer num = (Integer) arrayDeque.pollFirst();
                                int iIntValue3 = num != null ? num.intValue() : -1;
                                bs0 bs0Var = (bs0) cs0Var.f.get(Integer.valueOf(iIntValue3));
                                e13 e13VarN = (bs0Var == null || (e13Var = bs0Var.a) == null) ? null : e13Var.n();
                                if (e13VarN == null) {
                                    mxa mxaVar = cs0Var.a;
                                    mxaVar.getClass();
                                    e13 e13VarC = mxaVar.c(i, i2, Bitmap.Config.ARGB_8888);
                                    bs0Var = new bs0((t54) e13VarC);
                                    e13VarN = e13VarC.clone();
                                }
                                bs0Var.b = true;
                                try {
                                    cs0Var.f(iIntValue2, e13VarN);
                                    urd.l(e13VarN, null);
                                    cs0Var.f.remove(Integer.valueOf(iIntValue3));
                                    bs0Var.b = false;
                                    cs0Var.f.put(Integer.valueOf(iIntValue2), bs0Var);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        urd.l(e13VarN, th);
                                        throw th2;
                                    }
                                }
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        iIntValue = (int) (cs0Var.e * 0.5f);
                    } else {
                        int size = arrayList2.size();
                        iIntValue = ((Number) arrayList2.get(gwf.j((int) (size * 0.5f), 0, size - 1))).intValue();
                    }
                    cs0Var.g = iIntValue;
                    cs0Var.h = false;
                    return;
                    break;
                }
                break;
            case 1:
                py5 py5Var = (py5) this.o;
                int i6 = this.b;
                int i7 = this.c;
                if (py5Var.x0 && py5Var.y0 && py5Var.Y != null) {
                    try {
                        py5Var.Y.changeCaptureFormat(i6, i7, 0);
                        return;
                    } catch (Throwable th3) {
                        py5Var.c.reportException("FrameCapturerImpl", "", new ScreenShareException("Error change capture format", th3));
                        return;
                    }
                }
                return;
            case 2:
                ((pqe) ((mod) this.o).b).X.o(this.b, this.c);
                return;
            case 3:
                py5 py5Var2 = ((noc) this.o).o;
                if (py5Var2 != null) {
                    py5Var2.a(this.b, this.c);
                    return;
                }
                return;
            case 4:
                ((vhd) ((xw2) this.o).c).o.o(this.b, this.c);
                return;
            case 5:
                o4e o4eVar = (o4e) this.o;
                int i8 = o4eVar.i;
                int i9 = this.b;
                boolean z2 = true;
                if (i8 != i9) {
                    o4eVar.i = i9;
                    z = true;
                } else {
                    z = false;
                }
                int i10 = o4eVar.h;
                int i11 = this.c;
                if (i10 != i11) {
                    o4eVar.h = i11;
                } else {
                    z2 = z;
                }
                if (z2) {
                    o4eVar.f();
                    return;
                }
                return;
            case 6:
                ((SurfaceTextureHelper) this.o).lambda$setTextureSize$2(this.b, this.c);
                return;
            case 7:
                ((SurfaceViewRenderer) this.o).lambda$onFrameResolutionChanged$0(this.b, this.c);
                return;
            default:
                TextureViewRenderer.updateFrameDimensionsAndReportEvents$lambda$8((TextureViewRenderer) this.o, this.b, this.c);
                return;
        }
    }
}
