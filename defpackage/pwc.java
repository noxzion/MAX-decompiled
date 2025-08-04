package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class pwc {
    public final ip h;
    public final jb5 i;
    public final otf j;
    public CharSequence k;
    public int l;
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final Set c = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set d = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set e = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set f = Collections.newSetFromMap(new ConcurrentHashMap());
    public final Set g = Collections.newSetFromMap(new ConcurrentHashMap());
    public final CopyOnWriteArraySet m = new CopyOnWriteArraySet();

    public pwc(ip ipVar, jb5 jb5Var, otf otfVar) {
        this.h = ipVar;
        this.i = jb5Var;
        this.j = otfVar;
        if (((kp) ipVar).g.getBoolean("app.send.media.as.collage", true)) {
            this.l = 3;
        } else {
            this.l = 1;
        }
    }

    public static boolean k(tk7 tk7Var, rwc rwcVar) {
        tk7 tk7Var2 = rwcVar.a;
        if (tk7Var2 == null || tk7Var == null) {
            return false;
        }
        if ((tk7Var instanceof mz) && (tk7Var2 instanceof mz)) {
            return r1g.c(((mz) tk7Var).y0.q, ((mz) tk7Var2).y0.q);
        }
        if (tk7Var2.b == tk7Var.b) {
            return true;
        }
        return ct0.c(tk7Var.c(), tk7Var2.c());
    }

    public final int a(tk7 tk7Var, int i) {
        RuntimeException runtimeException;
        boolean zJ = j(tk7Var);
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        if (zJ) {
            return copyOnWriteArraySet.size();
        }
        rwc rwcVarH = h(tk7Var);
        if (rwcVarH != null) {
            rwcVarH.f = true;
            return g(tk7Var);
        }
        rwc rwcVar = new rwc(tk7Var);
        rwcVar.c = (kpa) this.b.get(Long.valueOf(tk7Var.b));
        Set set = this.e;
        if (i < 0 || i >= copyOnWriteArraySet.size()) {
            copyOnWriteArraySet.add(rwcVar);
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    try {
                        ((d66) it.next()).b(rwcVar);
                    } finally {
                    }
                }
            }
            n();
            return copyOnWriteArraySet.size();
        }
        ArrayList arrayList = new ArrayList(copyOnWriteArraySet);
        arrayList.add(i, rwcVar);
        copyOnWriteArraySet.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            rwc rwcVar2 = (rwc) it2.next();
            copyOnWriteArraySet.add(rwcVar2);
            if (set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    try {
                        ((d66) it3.next()).b(rwcVar2);
                    } finally {
                    }
                }
            }
            n();
        }
        return i + 1;
    }

    public final int b() {
        return c().size();
    }

    public final List c() {
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        if ((copyOnWriteArraySet instanceof Collection) && copyOnWriteArraySet.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                if (((rwc) next).f) {
                    arrayList.add(next);
                }
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return arrayList;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            rwc rwcVar = (rwc) it.next();
            if (rwcVar.f) {
                tk7 tk7Var = rwcVar.a;
                if ((tk7Var instanceof mz) && !kpa.b(rwcVar.c, tk7Var)) {
                    arrayList.add(new nz(tk7Var.a, tk7Var.a(), ((mz) tk7Var).y0));
                } else {
                    String strF = f(rwcVar);
                    if (strF != null) {
                        int i = tk7Var.a;
                        if (this.l == 2) {
                            i = 7;
                        }
                        arrayList.add(new ugd(i, strF));
                    } else {
                        arrayList.add(l(rwcVar));
                    }
                }
            }
        }
        return arrayList;
    }

    public final kpa e(tk7 tk7Var) {
        rwc rwcVarH = h(tk7Var);
        kpa kpaVar = rwcVarH != null ? rwcVarH.c : null;
        return kpaVar == null ? (kpa) this.b.get(Long.valueOf(tk7Var.b)) : kpaVar;
    }

    public final String f(rwc rwcVar) {
        kpa kpaVar = rwcVar.c;
        Uri uri = kpaVar != null ? kpaVar.X : null;
        Uri uri2 = kpaVar != null ? kpaVar.Y : null;
        Uri uri3 = kpaVar != null ? kpaVar.b : null;
        Uri uri4 = kpaVar != null ? kpaVar.a : null;
        if (uri == null) {
            if (uri2 != null) {
                return uri2.getPath();
            }
            if (uri3 != null) {
                return uri3.getPath();
            }
            if (uri4 != null) {
                return uri4.getPath();
            }
            return null;
        }
        Uri uriA = kpa.a(kpaVar, rwcVar.a);
        try {
            otf otfVar = this.j;
            Bitmap bitmapF = otfVar.F(uriA, true);
            Bitmap bitmapF2 = otfVar.F(uri, false);
            Canvas canvas = new Canvas(bitmapF);
            float width = bitmapF.getWidth() / bitmapF2.getWidth();
            canvas.scale(width, width);
            canvas.drawBitmap(bitmapF2, 0.0f, 0.0f, (Paint) null);
            File fileA = ((bf5) otfVar.b).a("jpg");
            at7.M(fileA.getAbsolutePath(), bitmapF, 100);
            return fileA.getAbsolutePath();
        } catch (Exception e) {
            udd.s("pwc", "getMediasForSend: exception", e);
            return uriA.toString();
        }
    }

    public final int g(tk7 tk7Var) {
        if (!j(tk7Var)) {
            return 0;
        }
        Iterator it = this.a.iterator();
        int i = 1;
        while (it.hasNext()) {
            rwc rwcVar = (rwc) it.next();
            if (rwcVar.f) {
                if (k(tk7Var, rwcVar)) {
                    break;
                }
                i++;
            }
        }
        return i;
    }

    public final rwc h(tk7 tk7Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        Object obj = null;
        if (copyOnWriteArraySet != null) {
            Iterator it = copyOnWriteArraySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                try {
                    if (k(tk7Var, (rwc) next)) {
                        obj = next;
                        break;
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
        }
        return (rwc) obj;
    }

    public final rwc i(int i) {
        List listEmptyList;
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        if ((copyOnWriteArraySet instanceof Collection) && copyOnWriteArraySet.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                try {
                    if (((rwc) next).f) {
                        arrayList.add(next);
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            listEmptyList = arrayList;
        }
        if (i < 0 || i >= listEmptyList.size()) {
            return null;
        }
        return (rwc) listEmptyList.get(i);
    }

    public final boolean j(tk7 tk7Var) {
        CopyOnWriteArraySet copyOnWriteArraySet = this.a;
        if ((copyOnWriteArraySet instanceof Collection) && copyOnWriteArraySet.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            try {
                rwc rwcVar = (rwc) it.next();
                if (rwcVar.f && k(tk7Var, rwcVar)) {
                    return true;
                }
            } catch (Throwable th) {
                throw new RuntimeException(th);
            }
        }
        return false;
    }

    public final ugd l(rwc rwcVar) {
        int i;
        int i2 = this.l;
        tk7 tk7Var = rwcVar.a;
        if (i2 != 2 && (i = tk7Var.a) == 3 && rwcVar.b != null) {
            return new g5f(i, tk7Var.a(), rwcVar.b, r1g.p(rwcVar.d) ? tk7Var.o : rwcVar.d);
        }
        int i3 = tk7Var.a;
        String strA = tk7Var.a();
        if (this.l == 2) {
            i3 = 7;
        }
        return new ugd(i3, strA);
    }

    public final void m(rwc rwcVar) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((mwc) it.next()).s1(rwcVar);
        }
    }

    public final void n() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((nwc) it.next()).B1(Collections.unmodifiableSet(this.a));
        }
    }

    public final void o(tk7 tk7Var, File file) {
        a(tk7Var, this.a.size());
        rwc rwcVarH = h(tk7Var);
        if (rwcVarH == null) {
            return;
        }
        tk7 tk7Var2 = rwcVarH.a;
        if (tk7Var2 instanceof mz) {
            mz mzVar = (mz) tk7Var2;
            mzVar.getClass();
            udd.q("mz", "Set downloaded file " + file.getPath());
            mzVar.B0 = file;
            String str = mzVar.y0.r;
            if (str == null || str.length() == 0) {
                m00 m00VarJ = mzVar.y0.j();
                m00VarJ.m = file.getPath();
                mzVar.y0 = m00VarJ.a();
            }
        }
        m(rwcVarH);
    }

    public final void p(int i) {
        if (b() > 1) {
            ip ipVar = this.h;
            if (i == 3) {
                ((kp) ipVar).i("app.send.media.as.collage", true);
            } else if (i == 1) {
                ((kp) ipVar).i("app.send.media.as.collage", false);
            }
        }
        this.l = i;
        for (vd9 vd9Var : this.d) {
            int i2 = this.l;
            tk7 tk7Var = vd9Var.X;
            if (tk7Var != null) {
                int i3 = tk7Var.a;
                if (i2 == 2) {
                    if (i3 == 1) {
                        vd9Var.f2(new sr1(7));
                    } else if (tk7Var.b()) {
                        vd9Var.f2(new sr1(8));
                    }
                } else if (i3 == 1) {
                    vd9Var.f2(new sr1(9));
                } else if (tk7Var.b()) {
                    vd9Var.f2(new sr1(10));
                }
            }
        }
    }

    public final void q(tk7 tk7Var, f3f f3fVar) {
        a(tk7Var, this.a.size());
        rwc rwcVarH = h(tk7Var);
        if (rwcVarH != null) {
            rwcVarH.b = f3fVar;
        }
        m(rwcVarH);
    }

    public final int r(tk7 tk7Var) {
        int iA;
        RuntimeException runtimeException;
        rwc rwcVar;
        CopyOnWriteArraySet copyOnWriteArraySet = this.m;
        if (copyOnWriteArraySet != null) {
            Iterator it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                try {
                    ((q56) it.next()).a(owc.a);
                } finally {
                }
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.a;
        int size = copyOnWriteArraySet2.size();
        boolean zJ = j(tk7Var);
        Set set = this.e;
        if (zJ) {
            Iterator it2 = copyOnWriteArraySet2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    rwcVar = null;
                    break;
                }
                rwcVar = (rwc) it2.next();
                if (k(tk7Var, rwcVar)) {
                    copyOnWriteArraySet2.remove(rwcVar);
                    break;
                }
            }
            if (rwcVar != null && set != null) {
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    try {
                        ((d66) it3.next()).a(rwcVar);
                    } finally {
                    }
                }
            }
            n();
            if (rwcVar != null && !tk7Var.c.equals(kpa.a(rwcVar.c, tk7Var).toString())) {
                m(rwcVar);
            }
            iA = 0;
        } else {
            rwc rwcVarH = h(tk7Var);
            if (rwcVarH != null) {
                copyOnWriteArraySet2.remove(rwcVarH);
                copyOnWriteArraySet2.add(rwcVarH);
                rwcVarH.f = true;
                if (set != null) {
                    Iterator it4 = set.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((d66) it4.next()).b(rwcVarH);
                        } finally {
                        }
                    }
                }
                n();
                iA = g(tk7Var);
            } else {
                iA = a(tk7Var, size);
            }
        }
        if (copyOnWriteArraySet != null) {
            Iterator it5 = copyOnWriteArraySet.iterator();
            while (it5.hasNext()) {
                try {
                    ((q56) it5.next()).a(owc.b);
                } finally {
                }
            }
        }
        return iA;
    }
}
