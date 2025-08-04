package defpackage;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.cache.Cache$CacheException;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class lgd implements bv0 {
    public static final HashSet i = new HashSet();
    public final File a;
    public final ba7 b;
    public final s39 c;
    public final HashMap d;
    public final Random e;
    public final boolean f;
    public long g;
    public Cache$CacheException h;

    public lgd(File file, ba7 ba7Var) {
        boolean zAdd;
        s39 s39Var = new s39(file);
        synchronized (lgd.class) {
            zAdd = i.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.a = file;
        this.b = ba7Var;
        this.c = s39Var;
        this.d = new HashMap();
        this.e = new Random();
        this.f = true;
        this.g = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new l44(this, conditionVariable, 1).start();
        conditionVariable.block();
    }

    public static void a(lgd lgdVar) throws NumberFormatException {
        long j;
        s39 s39Var = lgdVar.c;
        File file = lgdVar.a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (Cache$CacheException e) {
                lgdVar.h = e;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(strValueOf);
            lgdVar.h = new Cache$CacheException(sb.toString());
            return;
        }
        int length = fileArrListFiles.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                j = -1;
                break;
            }
            File file2 = fileArrListFiles[i2];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    new StringBuilder(String.valueOf(file2).length() + 20);
                    file2.delete();
                }
            }
            i2++;
        }
        lgdVar.g = j;
        if (j == -1) {
            try {
                lgdVar.g = f(file);
            } catch (IOException e2) {
                String strValueOf2 = String.valueOf(file);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 28);
                sb2.append("Failed to create cache UID: ");
                sb2.append(strValueOf2);
                String string = sb2.toString();
                oyb.b(string, e2);
                lgdVar.h = new Cache$CacheException(string, e2);
                return;
            }
        }
        try {
            s39Var.f(lgdVar.g);
            lgdVar.getClass();
            lgdVar.h(file, true, fileArrListFiles);
            rue it = gt6.j(((HashMap) s39Var.a).keySet()).iterator();
            while (it.hasNext()) {
                s39Var.g((String) it.next());
            }
            try {
                s39Var.j();
            } catch (IOException e3) {
                oyb.b("Storing index file failed", e3);
            }
        } catch (IOException e4) {
            String strValueOf3 = String.valueOf(file);
            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 36);
            sb3.append("Failed to initialize cache indices: ");
            sb3.append(strValueOf3);
            String string2 = sb3.toString();
            oyb.b(string2, e4);
            lgdVar.h = new Cache$CacheException(string2, e4);
        }
    }

    public static void e(File file) throws Cache$CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
        sb.append("Failed to create cache directory: ");
        sb.append(strValueOf);
        throw new Cache$CacheException(sb.toString());
    }

    public static long f(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? strValueOf.concat(".uid") : new String(strValueOf));
        if (file2.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(strValueOf2);
        throw new IOException(sb.toString());
    }

    public final void b(ogd ogdVar) {
        s39 s39Var = this.c;
        String str = ogdVar.a;
        s39Var.e(str).c.add(ogdVar);
        ArrayList arrayList = (ArrayList) this.d.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ba7) arrayList.get(size)).b(this, ogdVar);
            }
        }
        this.b.b(this, ogdVar);
    }

    public final synchronized void c(String str, qe4 qe4Var) {
        d();
        s39 s39Var = this.c;
        cw0 cw0VarE = s39Var.e(str);
        cw0VarE.e = cw0VarE.e.b(qe4Var);
        if (!r4.equals(r1)) {
            ((ew0) s39Var.e).q(cw0VarE);
        }
        try {
            this.c.j();
        } catch (IOException e) {
            throw new Cache$CacheException(e);
        }
    }

    public final synchronized void d() {
        Cache$CacheException cache$CacheException = this.h;
        if (cache$CacheException != null) {
            throw cache$CacheException;
        }
    }

    public final synchronized y54 g(String str) {
        cw0 cw0VarD;
        cw0VarD = this.c.d(str);
        return cw0VarD != null ? cw0VarD.e : y54.c;
    }

    public final void h(File file, boolean z, File[] fileArr) throws NumberFormatException {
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
                h(file2, false, file2.listFiles());
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                ogd ogdVarB = ogd.b(file2, -1L, this.c);
                if (ogdVarB != null) {
                    b(ogdVarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void i(ogd ogdVar) {
        cw0 cw0VarD = this.c.d(ogdVar.a);
        cw0VarD.getClass();
        long j = ogdVar.b;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = cw0VarD.d;
            if (i2 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (((aw0) arrayList.get(i2)).a == j) {
                arrayList.remove(i2);
                this.c.g(cw0VarD.b);
                notifyAll();
            } else {
                i2++;
            }
        }
    }

    public final void j(vv0 vv0Var) {
        String str = vv0Var.a;
        s39 s39Var = this.c;
        cw0 cw0VarD = s39Var.d(str);
        if (cw0VarD == null || !cw0VarD.c.remove(vv0Var)) {
            return;
        }
        File file = vv0Var.X;
        if (file != null) {
            file.delete();
        }
        s39Var.g(cw0VarD.b);
        ArrayList arrayList = (ArrayList) this.d.get(vv0Var.a);
        long j = vv0Var.c;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ba7 ba7Var = (ba7) arrayList.get(size);
                ba7Var.a.remove(vv0Var);
                ba7Var.b -= j;
            }
        }
        ba7 ba7Var2 = this.b;
        ba7Var2.a.remove(vv0Var);
        ba7Var2.b -= j;
    }

    public final void k() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.c.a).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((cw0) it.next()).c.iterator();
            while (it2.hasNext()) {
                vv0 vv0Var = (vv0) it2.next();
                if (vv0Var.X.length() != vv0Var.c) {
                    arrayList.add(vv0Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j((vv0) arrayList.get(i2));
        }
    }

    public final synchronized ogd l(long j, String str, long j2) {
        ogd ogdVarA;
        ogd ogdVar;
        d();
        cw0 cw0VarD = this.c.d(str);
        if (cw0VarD == null) {
            ogdVar = new ogd(str, j, j2, -9223372036854775807L, null);
        } else {
            while (true) {
                ogdVarA = cw0VarD.a(j, j2);
                if (!ogdVarA.o || ogdVarA.X.length() == ogdVarA.c) {
                    break;
                }
                k();
            }
            ogdVar = ogdVarA;
        }
        if (ogdVar.o) {
            return m(str, ogdVar);
        }
        cw0 cw0VarE = this.c.e(str);
        long j3 = ogdVar.c;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = cw0VarE.d;
            if (i2 >= arrayList.size()) {
                arrayList.add(new aw0(j, j3));
                return ogdVar;
            }
            aw0 aw0Var = (aw0) arrayList.get(i2);
            long j4 = aw0Var.a;
            if (j4 <= j) {
                long j5 = aw0Var.b;
                if (j5 == -1 || j4 + j5 > j) {
                    break;
                }
                i2++;
            } else {
                if (j3 == -1 || j + j3 > j4) {
                    break;
                }
                i2++;
            }
        }
        return null;
    }

    public final ogd m(String str, ogd ogdVar) {
        File file;
        if (!this.f) {
            return ogdVar;
        }
        File file2 = ogdVar.X;
        file2.getClass();
        file2.getName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cw0 cw0VarD = this.c.d(str);
        TreeSet treeSet = cw0VarD.c;
        swb.h(treeSet.remove(ogdVar));
        file2.getClass();
        File parentFile = file2.getParentFile();
        parentFile.getClass();
        File fileC = ogd.c(parentFile, cw0VarD.a, ogdVar.b, jCurrentTimeMillis);
        if (file2.renameTo(fileC)) {
            file = fileC;
        } else {
            String strValueOf = String.valueOf(file2);
            new StringBuilder(String.valueOf(fileC).length() + strValueOf.length() + 21);
            file = file2;
        }
        swb.h(ogdVar.o);
        ogd ogdVar2 = new ogd(ogdVar.a, ogdVar.b, ogdVar.c, jCurrentTimeMillis, file);
        treeSet.add(ogdVar2);
        ArrayList arrayList = (ArrayList) this.d.get(ogdVar.a);
        long j = ogdVar.c;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ba7 ba7Var = (ba7) arrayList.get(size);
                ba7Var.a.remove(ogdVar);
                ba7Var.b -= j;
                ba7Var.b(this, ogdVar2);
            }
        }
        ba7 ba7Var2 = this.b;
        ba7Var2.a.remove(ogdVar);
        ba7Var2.b -= j;
        ba7Var2.b(this, ogdVar2);
        return ogdVar2;
    }
}
