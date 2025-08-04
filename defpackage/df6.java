package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Debug;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class df6 extends l5e implements i26 {
    public File X;
    public int Y;
    public final /* synthetic */ ef6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df6(ef6 ef6Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ef6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((df6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new df6(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws IOException {
        File file;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        ef6 ef6Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            File fileI = ((mg5) ef6Var.c.getValue()).i("oneme_heap_dump.hprof");
            Debug.dumpHprofData(fileI.getAbsolutePath());
            zr7 immediate = ((n3a) ((pae) ef6Var.b.getValue())).c().getImmediate();
            cf6 cf6Var = new cf6(ef6Var, fileI, null);
            this.X = fileI;
            this.Y = 1;
            if (xs7.U(immediate, cf6Var, this) == pu3Var) {
                return pu3Var;
            }
            file = fileI;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = this.X;
            wx3.H(obj);
        }
        Context context = (Context) ef6Var.a.getValue();
        Uri uriF = ((mg5) ef6Var.c.getValue()).f(context, file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.STREAM", uriF);
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        intentCreateChooser.addFlags(268435456);
        Iterator<T> it = context.getPackageManager().queryIntentActivities(intentCreateChooser, 65536).iterator();
        while (it.hasNext()) {
            context.grantUriPermission(((ResolveInfo) it.next()).activityInfo.packageName, uriF, 3);
        }
        context.startActivity(intentCreateChooser);
        return jue.a;
    }
}
