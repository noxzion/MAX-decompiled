package defpackage;

import com.facebook.fresco.ui.common.ControllerListener2;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import com.facebook.fresco.ui.common.a;
import com.facebook.fresco.ui.common.c;
import com.facebook.fresco.ui.common.d;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class dr6 extends a implements Closeable, hdf {
    public final b69 a;
    public final d b;
    public final ur3 c;

    public dr6(b69 b69Var, d dVar, ur3 ur3Var) {
        this.a = b69Var;
        this.b = dVar;
        this.c = ur3Var;
    }

    @Override // defpackage.hdf
    public final void a(boolean z) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        ur3 ur3Var = this.c;
        b69 b69Var = this.a;
        d dVar = this.b;
        if (z) {
            b69Var.now();
            dVar.getClass();
            mdf mdfVar = mdf.b;
            dVar.getClass();
            dVar.getClass();
            if (!ur3Var.a || (copyOnWriteArrayList2 = (CopyOnWriteArrayList) ur3Var.h) == null || copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            c cVarB2 = dVar.b2();
            Iterator it = ((CopyOnWriteArrayList) ur3Var.h).iterator();
            while (it.hasNext()) {
                ((ImagePerfDataListener) it.next()).onImageVisibilityUpdated(cVarB2, mdfVar);
            }
            return;
        }
        b69Var.now();
        dVar.getClass();
        mdf mdfVar2 = mdf.c;
        dVar.getClass();
        dVar.getClass();
        if (!ur3Var.a || (copyOnWriteArrayList = (CopyOnWriteArrayList) ur3Var.h) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        c cVarB22 = dVar.b2();
        Iterator it2 = ((CopyOnWriteArrayList) ur3Var.h).iterator();
        while (it2.hasNext()) {
            ((ImagePerfDataListener) it2.next()).onImageVisibilityUpdated(cVarB22, mdfVar2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.Z1();
    }

    @Override // defpackage.hdf
    public final void onDraw() {
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onEmptyEvent(Object obj) {
        sq6 sq6Var = sq6.X;
        d dVar = this.b;
        dVar.getClass();
        this.c.p(dVar, sq6Var);
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onFailure(String str, Throwable th, ControllerListener2.Extras extras) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.a.now();
        d dVar = this.b;
        dVar.getClass();
        dVar.getClass();
        dVar.c = str;
        dVar.getClass();
        sq6 sq6Var = sq6.o;
        ur3 ur3Var = this.c;
        ur3Var.p(dVar, sq6Var);
        mdf mdfVar = mdf.c;
        dVar.getClass();
        dVar.getClass();
        if (!ur3Var.a || (copyOnWriteArrayList = (CopyOnWriteArrayList) ur3Var.h) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        c cVarB2 = dVar.b2();
        Iterator it = ((CopyOnWriteArrayList) ur3Var.h).iterator();
        while (it.hasNext()) {
            ((ImagePerfDataListener) it.next()).onImageVisibilityUpdated(cVarB2, mdfVar);
        }
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onFinalImageSet(String str, Object obj, ControllerListener2.Extras extras) {
        this.a.now();
        d dVar = this.b;
        dVar.getClass();
        dVar.getClass();
        dVar.getClass();
        dVar.c = str;
        dVar.Y = (oq6) obj;
        this.c.p(dVar, sq6.c);
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onIntermediateImageSet(String str, Object obj) {
        this.a.now();
        d dVar = this.b;
        dVar.getClass();
        dVar.c = str;
        dVar.Y = (oq6) obj;
        this.c.p(dVar, sq6.b);
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onRelease(String str, ControllerListener2.Extras extras) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.a.now();
        d dVar = this.b;
        dVar.getClass();
        dVar.c = str;
        sq6 sq6Var = sq6.Y;
        ur3 ur3Var = this.c;
        ur3Var.p(dVar, sq6Var);
        mdf mdfVar = mdf.c;
        dVar.getClass();
        dVar.getClass();
        if (!ur3Var.a || (copyOnWriteArrayList = (CopyOnWriteArrayList) ur3Var.h) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        c cVarB2 = dVar.b2();
        Iterator it = ((CopyOnWriteArrayList) ur3Var.h).iterator();
        while (it.hasNext()) {
            ((ImagePerfDataListener) it.next()).onImageVisibilityUpdated(cVarB2, mdfVar);
        }
    }

    @Override // com.facebook.fresco.ui.common.a, com.facebook.fresco.ui.common.ControllerListener2
    public final void onSubmit(String str, Object obj, ControllerListener2.Extras extras) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.a.now();
        d dVar = this.b;
        dVar.a2();
        dVar.getClass();
        dVar.c = str;
        dVar.X = obj;
        dVar.getClass();
        sq6 sq6Var = sq6.a;
        ur3 ur3Var = this.c;
        ur3Var.p(dVar, sq6Var);
        mdf mdfVar = mdf.b;
        dVar.getClass();
        dVar.getClass();
        if (!ur3Var.a || (copyOnWriteArrayList = (CopyOnWriteArrayList) ur3Var.h) == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        c cVarB2 = dVar.b2();
        Iterator it = ((CopyOnWriteArrayList) ur3Var.h).iterator();
        while (it.hasNext()) {
            ((ImagePerfDataListener) it.next()).onImageVisibilityUpdated(cVarB2, mdfVar);
        }
    }
}
