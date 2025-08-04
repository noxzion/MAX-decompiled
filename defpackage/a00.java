package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class a00 implements of3, yx7, j26 {
    public final /* synthetic */ b00 a;

    public /* synthetic */ a00(b00 b00Var) {
        this.a = b00Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        b00 b00Var = this.a;
        Throwable th = (Throwable) obj;
        b00Var.getClass();
        udd.s("AttachPreviewDiskCache", "onError", th);
        ((r4a) b00Var.b).c(new HandledException(th), true);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        this.a.getClass();
        HashMap map = new HashMap();
        for (File file : (List) obj) {
            String name = file.getName();
            String str = !name.endsWith(".png") ? null : name.split("_")[1];
            if (!r1g.p(str)) {
                map.put(str, Uri.fromFile(file));
            }
        }
        return map;
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        mg5 mg5Var = (mg5) this.a.c;
        mg5Var.getClass();
        File fileG = mg5.g(mg5Var.b(), "previewVideoCache");
        if (!lp.n(fileG) && !ex7Var.h()) {
            ex7Var.b();
        }
        File[] fileArrListFiles = fileG.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.b();
            return;
        }
        Arrays.sort(fileArrListFiles, new yz(0));
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fileArrListFiles.length && i < 200; i++) {
            arrayList.add(fileArrListFiles[i]);
        }
        if (ex7Var.h()) {
            return;
        }
        ex7Var.a(arrayList);
    }
}
