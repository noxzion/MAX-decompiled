package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes.dex */
public final class go9 {
    public final CharSequence a;
    public final long b;
    public final wna c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public go9(CharSequence charSequence, long j, wna wnaVar) {
        this.a = charSequence;
        this.b = j;
        this.c = wnaVar;
    }

    public static Bundle[] a(List list) {
        Bundle[] bundleArr = new Bundle[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            go9 go9Var = (go9) list.get(i);
            go9Var.getClass();
            Bundle bundle = new Bundle();
            CharSequence charSequence = go9Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", go9Var.b);
            wna wnaVar = go9Var.c;
            if (wnaVar != null) {
                bundle.putCharSequence("sender", wnaVar.a);
                bundle.putParcelable("sender_person", fo9.a(vna.b(wnaVar)));
            }
            String str = go9Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = go9Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = go9Var.d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }
}
