package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class jc3 {
    public final Bundle a;

    public jc3(mge mgeVar, Bundle bundle, mnc mncVar) {
        Bundle bundle2 = new Bundle();
        this.a = bundle2;
        bundle2.putParcelable("title", mgeVar);
        bundle2.putBundle(ApiProtocol.PARAM_PAYLOAD, bundle);
        if (mncVar != null) {
            bundle2.putString("stat_screen", mncVar.name());
        }
    }

    public final void a(kc3... kc3VarArr) {
        Bundle bundle = this.a;
        ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList("buttons");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList<>();
        }
        u23.M(parcelableArrayList, kc3VarArr);
        bundle.putParcelableArrayList("buttons", parcelableArrayList);
    }

    public final void b(int i, hge hgeVar) {
        Bundle bundle = this.a;
        ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList("buttons");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList<>();
        }
        parcelableArrayList.add(new kc3(i, hgeVar, 1, false));
        bundle.putParcelableArrayList("buttons", parcelableArrayList);
    }

    public final void c(int i, hge hgeVar) {
        Bundle bundle = this.a;
        ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList("buttons");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList<>();
        }
        parcelableArrayList.add(new kc3(i, hgeVar, 2, false));
        bundle.putParcelableArrayList("buttons", parcelableArrayList);
    }

    public final void d(int i, hge hgeVar) {
        Bundle bundle = this.a;
        ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList("buttons");
        if (parcelableArrayList == null) {
            parcelableArrayList = new ArrayList<>();
        }
        parcelableArrayList.add(new kc3(i, hgeVar, 3, false));
        bundle.putParcelableArrayList("buttons", parcelableArrayList);
    }

    public final ConfirmationBottomSheet e() {
        return new ConfirmationBottomSheet(this.a);
    }

    public final void f(mge mgeVar) {
        Bundle bundle = this.a;
        if (mgeVar == null) {
            bundle.remove("description");
        } else {
            bundle.putParcelable("description", mgeVar);
        }
    }
}
