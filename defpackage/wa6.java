package defpackage;

import android.content.Context;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class wa6 {
    public static void a(Context context, om7 om7Var) {
        int i = nm7.a;
        l0g l0gVar = new l0g(context, l0g.A0, nk.d, ka6.c);
        ArrayList arrayList = new ArrayList();
        LocationRequest locationRequest = new LocationRequest();
        kjd.W(100);
        locationRequest.a = 100;
        arrayList.add(locationRequest);
        pm7 pm7Var = new pm7(arrayList, false, false);
        bq0 bq0Var = new bq0();
        bq0Var.c = true;
        bq0Var.d = new ple(pm7Var);
        bq0Var.b = 2426;
        n6g n6gVarC = l0gVar.c(0, bq0Var.a());
        n6gVarC.i(new va6(om7Var));
        Objects.requireNonNull(om7Var);
        n6gVarC.c(cee.a, new va6(om7Var));
    }
}
