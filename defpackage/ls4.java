package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.photoeditor.view.BrushWidthViewImpl;

/* loaded from: classes2.dex */
public final class ls4 implements os4 {
    public final ps4 a;
    public jpa b;
    public nu7 c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int f = -65536;
    public float g = 24.0f;
    public boolean h = false;

    public ls4(ps4 ps4Var) {
        this.a = ps4Var;
        ps4Var.setListener(this);
    }

    public final js4 a() {
        Integer num;
        ps4 ps4Var = this.a;
        List<is4> layers = ps4Var.getLayers();
        ArrayList arrayList = this.d;
        Rect bounds = ps4Var.getBounds();
        boolean z = ps4Var.C0;
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator<is4> it = layers.iterator();
        int i = 1;
        while (true) {
            o97 o97Var = null;
            if (!it.hasNext()) {
                break;
            }
            is4 next = it.next();
            if (next instanceof rn4) {
                rn4 rn4Var = (rn4) next;
                o97Var = new o97(i, rn4Var.c.getColor(), rn4Var.c.getStrokeWidth(), rn4Var.a);
            }
            if (o97Var != null) {
                arrayList2.add(o97Var);
                map.put(next, Integer.valueOf(i));
                i++;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            w9 w9Var = (w9) it2.next();
            v33 v33Var = (!(w9Var instanceof w9) || (num = (Integer) map.get(w9Var.a)) == null) ? null : new v33(num.intValue());
            if (v33Var != null) {
                arrayList3.add(v33Var);
            }
        }
        return new js4(arrayList2, arrayList3, bounds, z);
    }

    public final void b() {
        jpa jpaVar = this.b;
        if (jpaVar != null) {
            boolean z = !this.e.isEmpty();
            ArrayList arrayList = this.d;
            boolean z2 = !arrayList.isEmpty();
            boolean z3 = !arrayList.isEmpty();
            boolean z4 = this.h;
            npa npaVar = jpaVar.e;
            npaVar.getClass();
            npa npaVar2 = new npa(z, z2, z3, npaVar.o, npaVar.X, z4, npaVar.Z);
            jpaVar.e = npaVar2;
            jpaVar.a.a(npaVar2);
        }
    }

    public final void c(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ps4 ps4Var = this.a;
        if (action == 0) {
            motionEvent.getX();
            motionEvent.getY();
            List<is4> layers = ps4Var.getLayers();
            for (int size = layers.size() - 1; size >= 0; size--) {
                layers.get(size);
            }
            rn4 rn4Var = new rn4(this.f, this.g);
            nu7 nu7Var = new nu7();
            nu7Var.b = new ArrayList();
            nu7Var.a = rn4Var;
            this.c = nu7Var;
            ((ArrayList) nu7Var.b).add(new tn4(motionEvent.getX(), motionEvent.getY()));
            ps4Var.a.add(rn4Var);
            ps4Var.invalidate();
            jpa jpaVar = this.b;
            if (jpaVar != null) {
                ((BrushWidthViewImpl) jpaVar.a.x0).setVisibility(8);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nu7 nu7Var2 = this.c;
            if (nu7Var2 != null) {
                nu7Var2.w(motionEvent);
            }
            nu7 nu7Var3 = this.c;
            if (nu7Var3 != null) {
                w9 w9VarM = nu7Var3.m();
                this.e.clear();
                this.d.add(w9VarM);
            }
            this.c = null;
            this.h = true;
            b();
        } else {
            nu7 nu7Var4 = this.c;
            if (nu7Var4 != null) {
                nu7Var4.w(motionEvent);
            }
        }
        ps4Var.invalidate();
    }
}
