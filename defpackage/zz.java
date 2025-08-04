package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements of3, yx7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b00 b;
    public final /* synthetic */ o10 c;

    public /* synthetic */ zz(b00 b00Var, o10 o10Var, int i) {
        this.a = i;
        this.b = b00Var;
        this.c = o10Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Uri uri = (Uri) obj;
        switch (this.a) {
            case 0:
                this.b.d.put(this.c.q, uri);
                break;
            default:
                this.b.d.put(this.c.q, uri);
                break;
        }
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        File[] fileArrListFiles;
        b00 b00Var = this.b;
        b00Var.getClass();
        Locale locale = Locale.ENGLISH;
        String strI = wn6.i("preview_", this.c.q, "_.png");
        mg5 mg5Var = (mg5) b00Var.c;
        mg5Var.getClass();
        File fileG = mg5.g(mg5Var.b(), "previewVideoCache");
        File file = null;
        if (lp.n(fileG) && (fileArrListFiles = fileG.listFiles()) != null && fileArrListFiles.length != 0) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                File file2 = fileArrListFiles[i];
                if (r1g.c(file2.getName(), strI)) {
                    file = file2;
                    break;
                }
                i++;
            }
        }
        if (ex7Var.h()) {
            return;
        }
        if (file == null) {
            ex7Var.b();
        } else {
            ex7Var.a(file);
        }
    }
}
