package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class u3g extends a {
    public final GoogleSignInOptions O0;

    public u3g(Context context, Looper looper, h2d h2dVar, GoogleSignInOptions googleSignInOptions, oa6 oa6Var, pa6 pa6Var) {
        ox3 ox3Var;
        super(context, looper, 91, h2dVar, oa6Var, pa6Var);
        if (googleSignInOptions != null) {
            ox3Var = new ox3();
            ox3Var.d = new HashSet();
            ox3Var.h = new HashMap();
            ox3Var.d = new HashSet(googleSignInOptions.b);
            ox3Var.a = googleSignInOptions.X;
            ox3Var.b = googleSignInOptions.Y;
            ox3Var.c = googleSignInOptions.o;
            ox3Var.e = googleSignInOptions.Z;
            ox3Var.f = googleSignInOptions.c;
            ox3Var.g = googleSignInOptions.w0;
            ox3Var.h = GoogleSignInOptions.c(googleSignInOptions.x0);
            ox3Var.i = googleSignInOptions.y0;
        } else {
            ox3Var = new ox3();
            ox3Var.d = new HashSet();
            ox3Var.h = new HashMap();
        }
        byte[] bArr = new byte[16];
        s1g.a.nextBytes(bArr);
        ox3Var.i = Base64.encodeToString(bArr, 11);
        Set<Scope> set = (Set) h2dVar.c;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = (HashSet) ox3Var.d;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        this.O0 = ox3Var.b();
    }

    @Override // defpackage.ok
    public final int g() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof p6g ? (p6g) iInterfaceQueryLocalInterface : new p6g(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", 4);
    }

    @Override // com.google.android.gms.common.internal.a
    public final String p() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
