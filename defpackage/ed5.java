package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class ed5 {
    public final xb4 a = new xb4(3);
    public final mb5 b;
    public final t52 c;
    public final to8 d;
    public final zxe e;
    public final ft8 f;
    public final j3f g;
    public final gd5 h;
    public final fd5 i;
    public final dd5 j;

    public ed5(mb5 mb5Var, u74 u74Var, t52 t52Var, to8 to8Var, zxe zxeVar, ft8 ft8Var, j3f j3fVar, gd5 gd5Var, fd5 fd5Var, dd5 dd5Var) {
        this.b = mb5Var;
        this.c = t52Var;
        this.d = to8Var;
        this.e = zxeVar;
        this.f = ft8Var;
        this.g = j3fVar;
        this.h = gd5Var;
        this.i = fd5Var;
        this.j = dd5Var;
    }

    public final List a(File file, xv0 xv0Var, gvf gvfVar) {
        xv0 xv0Var2;
        vbe vbeVar;
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            xv0 xv0Var3 = xv0.Y;
            if (xv0Var != null) {
                xv0Var2 = xv0Var;
            } else {
                gd5 gd5Var = this.h;
                gd5Var.getClass();
                String absolutePath = file2.getAbsolutePath();
                File file3 = gd5Var.d;
                bf5 bf5Var = gd5Var.a;
                if (file3 == null) {
                    gd5Var.d = ((mg5) bf5Var).m();
                }
                if (absolutePath.startsWith(gd5Var.d.getAbsolutePath())) {
                    xv0Var2 = xv0.b;
                } else {
                    String absolutePath2 = file2.getAbsolutePath();
                    if (gd5Var.e == null) {
                        mg5 mg5Var = (mg5) bf5Var;
                        mg5Var.getClass();
                        gd5Var.e = mg5.g(mg5Var.b(), "audioCache");
                    }
                    if (absolutePath2.startsWith(gd5Var.e.getAbsolutePath())) {
                        xv0Var2 = xv0.c;
                    } else {
                        String absolutePath3 = file2.getAbsolutePath();
                        if (gd5Var.f == null) {
                            mg5 mg5Var2 = (mg5) bf5Var;
                            mg5Var2.getClass();
                            gd5Var.f = mg5.g(mg5Var2.b(), "stickerCache");
                        }
                        if (absolutePath3.startsWith(gd5Var.f.getAbsolutePath())) {
                            xv0Var2 = xv0.X;
                        } else {
                            String absolutePath4 = file2.getAbsolutePath();
                            if (gd5Var.g == null) {
                                mg5 mg5Var3 = (mg5) bf5Var;
                                mg5Var3.getClass();
                                gd5Var.g = mg5.g(mg5Var3.b(), "gifCache");
                            }
                            if (absolutePath4.startsWith(gd5Var.g.getAbsolutePath())) {
                                xv0Var2 = xv0.o;
                            } else {
                                String absolutePath5 = file2.getAbsolutePath();
                                if (gd5Var.c == null) {
                                    mg5 mg5Var4 = (mg5) bf5Var;
                                    mg5Var4.getClass();
                                    gd5Var.c = mg5.g(mg5Var4.b(), "upload");
                                }
                                String absolutePath6 = gd5Var.c.getAbsolutePath();
                                if (absolutePath5.startsWith(absolutePath6) && (absolutePath5.startsWith(File.separator, absolutePath6.length()) || absolutePath5.length() == absolutePath6.length())) {
                                    xv0Var2 = xv0Var3;
                                } else {
                                    String absolutePath7 = file2.getAbsolutePath();
                                    if (gd5Var.h == null) {
                                        mg5 mg5Var5 = (mg5) bf5Var;
                                        mg5Var5.getClass();
                                        gd5Var.h = mg5.g(mg5Var5.b(), "exo_files_cache");
                                    }
                                    if (absolutePath7.startsWith(gd5Var.h.getAbsolutePath())) {
                                        xv0Var2 = xv0.Z;
                                    } else {
                                        String absolutePath8 = file2.getAbsolutePath();
                                        if (gd5Var.i == null) {
                                            mg5 mg5Var6 = (mg5) bf5Var;
                                            mg5Var6.getClass();
                                            gd5Var.i = mg5.g(mg5Var6.b(), "videoCache");
                                        }
                                        xv0Var2 = absolutePath8.startsWith(gd5Var.i.getAbsolutePath()) ? xv0.w0 : xv0.x0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (file2.isDirectory()) {
                arrayList.addAll(a(file2, xv0Var2, gvfVar));
            } else if (xv0Var2 != xv0Var3 || (vbeVar = (vbe) gvfVar.b) == null) {
                arrayList.add(new jv0(file2, xv0Var2));
            } else {
                Iterator it = ((HashSet) vbeVar.a).iterator();
                while (it.hasNext()) {
                    if (((File) it.next()).equals(file2)) {
                        udd.p("vbe", "canBeRemoved: skip file: %s", file2);
                        break;
                    }
                }
                arrayList.add(new jv0(file2, xv0Var2));
            }
        }
        return arrayList;
    }
}
