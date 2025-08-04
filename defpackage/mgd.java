package defpackage;

import android.database.SQLException;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.datasource.cache.Cache$CacheException;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class mgd implements av0 {
    public static final HashSet j = new HashSet();
    public final File a;
    public final kv0 b;
    public final mif c;
    public final b2b d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public Cache$CacheException i;

    public mgd(File file, kv0 kv0Var, c04 c04Var, boolean z) {
        nxc nxcVar;
        boolean zAdd;
        b2b b2bVar = null;
        int i = 1;
        mif mifVar = new mif();
        mifVar.a = new HashMap();
        mifVar.b = new SparseArray();
        mifVar.c = new SparseBooleanArray();
        mifVar.o = new SparseBooleanArray();
        if (c04Var != null) {
            nxcVar = new nxc();
            nxcVar.b = c04Var;
            nxcVar.c = new SparseArray();
        } else {
            nxcVar = null;
        }
        ew0 ew0Var = new ew0(new File(file, "cached_content_index.exi"), 1);
        if (nxcVar == null || z) {
            int i2 = oze.a;
            mifVar.X = ew0Var;
            mifVar.Y = nxcVar;
        } else {
            mifVar.X = nxcVar;
            mifVar.Y = ew0Var;
        }
        if (c04Var != null && !z) {
            b2bVar = new b2b(i, c04Var);
        }
        synchronized (mgd.class) {
            zAdd = j.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.a = file;
        this.b = kv0Var;
        this.c = mifVar;
        this.d = b2bVar;
        this.e = new HashMap();
        this.f = new Random();
        this.g = true;
        this.h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new l44(this, conditionVariable, 2).start();
        conditionVariable.block();
    }

    public static void a(mgd mgdVar) throws NumberFormatException {
        long j2;
        mif mifVar = mgdVar.c;
        File file = mgdVar.a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (Cache$CacheException e) {
                mgdVar.i = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            ez3.A(str);
            mgdVar.i = new Cache$CacheException(str);
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                j2 = -1;
                break;
            }
            File file2 = fileArrListFiles[i];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j2 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    ez3.A("Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i++;
        }
        mgdVar.h = j2;
        if (j2 == -1) {
            try {
                mgdVar.h = f(file);
            } catch (IOException e2) {
                String str2 = "Failed to create cache UID: " + file;
                ez3.B(str2, e2);
                mgdVar.i = new Cache$CacheException(str2, e2);
                return;
            }
        }
        try {
            mifVar.i(mgdVar.h);
            b2b b2bVar = mgdVar.d;
            if (b2bVar != null) {
                b2bVar.A(mgdVar.h);
                HashMap mapX = b2bVar.x();
                mgdVar.j(file, true, fileArrListFiles, mapX);
                b2bVar.C(mapX.keySet());
            } else {
                mgdVar.j(file, true, fileArrListFiles, null);
            }
            rue it = gt6.j(((HashMap) mifVar.a).keySet()).iterator();
            while (it.hasNext()) {
                mifVar.j((String) it.next());
            }
            try {
                mifVar.o();
            } catch (IOException e3) {
                ez3.B("Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String str3 = "Failed to initialize cache indices: " + file;
            ez3.B(str3, e4);
            mgdVar.i = new Cache$CacheException(str3, e4);
        }
    }

    public static void e(File file) throws Cache$CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        ez3.A(str);
        throw new Cache$CacheException(str);
    }

    public static long f(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, hr1.g(Long.toString(jAbs, 16), ".uid"));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    public final void b(pgd pgdVar) {
        mif mifVar = this.c;
        String str = pgdVar.a;
        mifVar.h(str).c.add(pgdVar);
        ArrayList arrayList = (ArrayList) this.e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((kv0) arrayList.get(size)).b(this, pgdVar);
            }
        }
        this.b.b(this, pgdVar);
    }

    public final synchronized void c(String str, nu7 nu7Var) {
        d();
        mif mifVar = this.c;
        dw0 dw0VarH = mifVar.h(str);
        dw0VarH.e = dw0VarH.e.b(nu7Var);
        if (!r4.equals(r1)) {
            ((fw0) mifVar.X).d(dw0VarH);
        }
        try {
            this.c.o();
        } catch (IOException e) {
            throw new Cache$CacheException(e);
        }
    }

    public final synchronized void d() {
        Cache$CacheException cache$CacheException = this.i;
        if (cache$CacheException != null) {
            throw cache$CacheException;
        }
    }

    public final synchronized long g(long j2, String str, long j3) {
        long j4;
        long j5 = j3 == -1 ? Long.MAX_VALUE : j2 + j3;
        long j6 = j5 < 0 ? Long.MAX_VALUE : j5;
        long j7 = j2;
        j4 = 0;
        while (j7 < j6) {
            long jH = h(j7, str, j6 - j7);
            if (jH > 0) {
                j4 += jH;
            } else {
                jH = -jH;
            }
            j7 += jH;
        }
        return j4;
    }

    public final synchronized long h(long j2, String str, long j3) {
        dw0 dw0VarF;
        if (j3 == -1) {
            j3 = Long.MAX_VALUE;
        }
        dw0VarF = this.c.f(str);
        return dw0VarF != null ? dw0VarF.a(j2, j3) : -j3;
    }

    public final synchronized z54 i(String str) {
        dw0 dw0VarF;
        dw0VarF = this.c.f(str);
        return dw0VarF != null ? dw0VarF.e : z54.c;
    }

    public final void j(File file, boolean z, File[] fileArr, HashMap map) throws NumberFormatException {
        long j2;
        long j3;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                j(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                lv0 lv0Var = map != null ? (lv0) map.remove(name) : null;
                if (lv0Var != null) {
                    j3 = lv0Var.a;
                    j2 = lv0Var.b;
                } else {
                    j2 = -9223372036854775807L;
                    j3 = -1;
                }
                pgd pgdVarB = pgd.b(file2, j3, j2, this.c);
                if (pgdVarB != null) {
                    b(pgdVarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void k(pgd pgdVar) {
        dw0 dw0VarF = this.c.f(pgdVar.a);
        dw0VarF.getClass();
        long j2 = pgdVar.b;
        int i = 0;
        while (true) {
            ArrayList arrayList = dw0VarF.d;
            if (i >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (((bw0) arrayList.get(i)).a == j2) {
                arrayList.remove(i);
                this.c.j(dw0VarF.b);
                notifyAll();
            } else {
                i++;
            }
        }
    }

    public final synchronized void l(String str) {
        dw0 dw0VarF;
        synchronized (this) {
            try {
                dw0VarF = this.c.f(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = ((dw0VarF == null || dw0VarF.c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) dw0VarF.c)).iterator();
        while (it.hasNext()) {
            m((wv0) it.next());
        }
    }

    public final void m(wv0 wv0Var) throws DatabaseIOException {
        String str = wv0Var.a;
        mif mifVar = this.c;
        dw0 dw0VarF = mifVar.f(str);
        if (dw0VarF == null || !dw0VarF.c.remove(wv0Var)) {
            return;
        }
        File file = wv0Var.X;
        if (file != null) {
            file.delete();
        }
        b2b b2bVar = this.d;
        if (b2bVar != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) b2bVar.c).getClass();
                try {
                    ((c04) b2bVar.b).getWritableDatabase().delete((String) b2bVar.c, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (IOException unused) {
                c3d.o("Failed to remove file index entry for: ", name);
            }
        }
        mifVar.j(dw0VarF.b);
        ArrayList arrayList = (ArrayList) this.e.get(wv0Var.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((kv0) arrayList.get(size)).a(this, wv0Var);
            }
        }
        this.b.a(this, wv0Var);
    }

    public final void n() throws DatabaseIOException {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.a).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((dw0) it.next()).c.iterator();
            while (it2.hasNext()) {
                wv0 wv0Var = (wv0) it2.next();
                File file = wv0Var.X;
                file.getClass();
                if (file.length() != wv0Var.c) {
                    arrayList.add(wv0Var);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m((wv0) arrayList.get(i));
        }
    }

    public final synchronized pgd o(long j2, String str, long j3) {
        pgd pgdVarB;
        pgd pgdVar;
        d();
        dw0 dw0VarF = this.c.f(str);
        if (dw0VarF == null) {
            pgdVar = new pgd(str, j2, j3, -9223372036854775807L, null);
        } else {
            while (true) {
                pgdVarB = dw0VarF.b(j2, j3);
                if (!pgdVarB.o) {
                    break;
                }
                File file = pgdVarB.X;
                file.getClass();
                if (file.length() == pgdVarB.c) {
                    break;
                }
                n();
            }
            pgdVar = pgdVarB;
        }
        if (pgdVar.o) {
            return p(str, pgdVar);
        }
        dw0 dw0VarH = this.c.h(str);
        long j4 = pgdVar.c;
        int i = 0;
        while (true) {
            ArrayList arrayList = dw0VarH.d;
            if (i >= arrayList.size()) {
                arrayList.add(new bw0(j2, j4));
                return pgdVar;
            }
            bw0 bw0Var = (bw0) arrayList.get(i);
            long j5 = bw0Var.a;
            if (j5 <= j2) {
                long j6 = bw0Var.b;
                if (j6 == -1 || j5 + j6 > j2) {
                    break;
                }
                i++;
            } else {
                if (j4 == -1 || j2 + j4 > j5) {
                    break;
                }
                i++;
            }
        }
        return null;
    }

    public final pgd p(String str, pgd pgdVar) throws SQLException {
        boolean z;
        File file;
        if (!this.g) {
            return pgdVar;
        }
        File file2 = pgdVar.X;
        file2.getClass();
        String name = file2.getName();
        long j2 = pgdVar.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        b2b b2bVar = this.d;
        if (b2bVar != null) {
            try {
                b2bVar.D(j2, name, jCurrentTimeMillis);
            } catch (IOException unused) {
                ez3.j0("Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        dw0 dw0VarF = this.c.f(str);
        dw0VarF.getClass();
        TreeSet treeSet = dw0VarF.c;
        oyb.k(treeSet.remove(pgdVar));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = pgd.c(parentFile, dw0VarF.a, pgdVar.b, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                ez3.j0("Failed to rename " + file2 + " to " + fileC);
                file = file2;
            }
        } else {
            file = file2;
        }
        oyb.k(pgdVar.o);
        pgd pgdVar2 = new pgd(pgdVar.a, pgdVar.b, pgdVar.c, jCurrentTimeMillis, file);
        treeSet.add(pgdVar2);
        ArrayList arrayList = (ArrayList) this.e.get(pgdVar.a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((kv0) arrayList.get(size)).d(this, pgdVar, pgdVar2);
            }
        }
        this.b.d(this, pgdVar, pgdVar2);
        return pgdVar2;
    }
}
