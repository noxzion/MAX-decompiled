package defpackage;

import android.content.SharedPreferences;
import java.util.Collections;

/* loaded from: classes2.dex */
public final /* synthetic */ class idf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ kdf b;

    public /* synthetic */ idf(kdf kdfVar, int i) {
        this.a = i;
        this.b = kdfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kdf kdfVar = this.b;
        boolean z = true;
        switch (this.a) {
            case 0:
                kdfVar.getClass();
                k4b.w0.Y.a(kdfVar.m);
                break;
            case 1:
                ((ldf) kdfVar.a.getValue()).a();
                nae naeVar = (nae) kdfVar.c.getValue();
                naeVar.getClass();
                udd.q("nae", "syncAll");
                naeVar.e.b(new vr2((Object) naeVar, (Object) Collections.emptyList(), true, 4));
                break;
            default:
                ldf ldfVar = (ldf) kdfVar.a.getValue();
                qna qnaVar = (qna) kdfVar.e.getValue();
                qnaVar.getClass();
                String[] strArr = qna.d;
                int i = 0;
                while (true) {
                    if (i < 2) {
                        String str = strArr[i];
                        otf otfVar = qnaVar.c;
                        if (((SharedPreferences) ((r7e) otfVar.b).getValue()).getBoolean(str, false) || d8.d(qnaVar.a, str) != 0) {
                            i++;
                        } else {
                            udd.q("kdf", "forceContactsSync");
                            String[] strArr2 = qna.d;
                            boolean zB = qnaVar.b(qna.f);
                            SharedPreferences.Editor editorEdit = ((SharedPreferences) ((r7e) otfVar.b).getValue()).edit();
                            for (int i2 = 0; i2 < 2; i2++) {
                                editorEdit.putBoolean(strArr2[i2], zB);
                            }
                            editorEdit.apply();
                        }
                    } else {
                        z = false;
                    }
                }
                ldfVar.b(z);
                break;
        }
    }
}
