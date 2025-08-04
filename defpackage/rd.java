package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class rd implements em6 {
    public static final Pattern d = Pattern.compile("^bytes \\*/([0-9]+)");
    public static final Pattern e = Pattern.compile(".*filename=\".*\\.(\\w+)\".*");
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final t97 b;
    public final zpe c;

    public rd(t97 t97Var, zpe zpeVar) {
        this.b = t97Var;
        this.c = zpeVar;
    }

    public static boolean d(rd rdVar, xbc xbcVar, long j) {
        rdVar.getClass();
        if (xbcVar.o != 416) {
            return false;
        }
        String strA = xbcVar.Y.a("Content-Range");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return false;
        }
        Matcher matcher = d.matcher(strA);
        return matcher.find() && ((long) Integer.parseInt(matcher.group(1))) == j;
    }

    public static File e(rd rdVar, File file, File file2, String str) throws Throwable {
        File fileG;
        rdVar.getClass();
        try {
            if (!r1g.p(str)) {
                String name = file2.getName();
                int iE0 = h0e.e0(name, '.', 0, 6);
                if (iE0 >= 0) {
                    name = name.substring(0, iE0);
                }
                file2 = new File(file2.getParentFile(), name + "." + str);
            }
            fileG = zl3.g(file2.getParentFile(), file2.getName());
            try {
                ete.r(file, fileG);
                file.delete();
            } catch (IOException e2) {
                e = e2;
                udd.s("rd", e.getMessage(), null);
                return fileG;
            }
        } catch (IOException e3) {
            e = e3;
            fileG = null;
        }
        return fileG;
    }

    public static String f(rd rdVar, xbc xbcVar) {
        rdVar.getClass();
        String strA = xbcVar.Y.a("Content-Disposition");
        if (strA == null) {
            strA = null;
        }
        if (r1g.p(strA)) {
            return null;
        }
        Matcher matcher = e.matcher(strA);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public static void g(rd rdVar, qd qdVar, String str) {
        rdVar.getClass();
        synchronized (qdVar.a) {
            qdVar.a.clear();
        }
        rdVar.a.remove(str);
    }

    public static void h(rd rdVar, qd qdVar, File file) {
        rdVar.getClass();
        file.delete();
        synchronized (qdVar.a) {
            try {
                Iterator it = qdVar.a.iterator();
                while (it.hasNext()) {
                    try {
                        ((bm6) it.next()).b();
                    } catch (Throwable th) {
                        udd.s("rd", "failed to notify listener on url expired", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static File i(File file, String str) {
        return new File(file.getParent(), file.getName() + "_part_" + str);
    }

    @Override // defpackage.em6
    public final void a(File file, String str) {
        qd qdVar = (qd) this.a.get(i(file, str).getAbsolutePath());
        if (qdVar != null) {
            qdVar.b.d();
            synchronized (qdVar.a) {
                try {
                    Iterator it = qdVar.a.iterator();
                    while (it.hasNext()) {
                        ((bm6) it.next()).d();
                    }
                } finally {
                }
            }
        }
    }

    @Override // defpackage.em6
    public final boolean b(String str, File file, bm6 bm6Var, String str2) {
        udd.p("rd", "downloadFile url = %s", str);
        File fileI = i(file, str2);
        if (this.a.containsKey(fileI.getAbsolutePath())) {
            qd qdVar = (qd) this.a.get(fileI.getAbsolutePath());
            if (qdVar != null) {
                synchronized (qdVar.a) {
                    for (int i = 0; i < qdVar.a.size(); i++) {
                        try {
                            if (((bm6) qdVar.a.get(i)).getDownloadContext().equals(bm6Var.getDownloadContext())) {
                                udd.q("rd", "file already downloading in listener context, do nothing return false");
                                return false;
                            }
                        } finally {
                        }
                    }
                    udd.q("rd", "file already downloading add listener and return true");
                    qdVar.a.add(bm6Var);
                }
            }
            return true;
        }
        try {
            s86 s86Var = new s86();
            s86Var.q(str);
            s86Var.p(UUID.randomUUID().toString());
            if (fileI.exists() && fileI.length() > 0) {
                udd.q("rd", "resume download file, downloaded size: " + fileI.length());
                ((xe6) s86Var.c).f("Range", "bytes=" + fileI.length() + "-");
            }
            lac lacVarJ = s86Var.j();
            y0c y0cVarB = ((qw9) this.b.getValue()).b(lacVarJ);
            qd qdVar2 = new qd(y0cVarB);
            synchronized (qdVar2.a) {
                qdVar2.a.add(bm6Var);
                this.a.put(fileI.getAbsolutePath(), qdVar2);
            }
            pd pdVar = new pd();
            pdVar.Y = this;
            pdVar.b = lacVarJ;
            pdVar.c = qdVar2;
            pdVar.o = fileI;
            pdVar.X = file;
            pdVar.a = false;
            y0cVarB.e(pdVar);
            udd.q("rd", "start file download");
            return true;
        } catch (IllegalArgumentException unused) {
            bm6Var.a();
            fileI.delete();
            return false;
        }
    }

    @Override // defpackage.em6
    public final void c(bm6 bm6Var) {
        if (bm6Var != null) {
            for (qd qdVar : this.a.values()) {
                synchronized (qdVar.a) {
                    qdVar.a.remove(bm6Var);
                }
            }
        }
    }
}
