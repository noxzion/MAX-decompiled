package one.me.settings;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.b6d;
import defpackage.hc9;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mge;
import defpackage.x54;
import java.util.ArrayList;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lone/me/settings/SettingsAvatarBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "<init>", "()V", "a6d", "settings-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SettingsAvatarBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] G0 = {new khb(SettingsAvatarBottomSheet.class, "title", "getTitle()Lone/me/sdk/uikit/common/TextSource;", 0), m4b.g(m7c.a, SettingsAvatarBottomSheet.class, "description", "getDescription()Lone/me/sdk/uikit/common/TextSource;", 0), new khb(SettingsAvatarBottomSheet.class, "buttons", "getButtons()Ljava/util/ArrayList;", 0), new khb(SettingsAvatarBottomSheet.class, ApiProtocol.PARAM_PAYLOAD, "getPayload()Landroid/os/Bundle;", 0), new hc9(SettingsAvatarBottomSheet.class, "isCallbackSent", "isCallbackSent()Z")};
    public final jr C0;
    public final jr D0;
    public final jr E0;
    public final jr F0;

    public SettingsAvatarBottomSheet(Bundle bundle, x54 x54Var) {
        super(bundle);
        this.C0 = new jr(mge.class, "title");
        this.D0 = new jr(mge.class, null, "description");
        this.E0 = new jr(ArrayList.class, new ArrayList(), "buttons");
        this.F0 = new jr(Boolean.class, Boolean.FALSE, "callback_sent");
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        k77[] k77VarArr = G0;
        k77 k77Var = k77VarArr[0];
        CharSequence charSequenceA = ((mge) this.C0.a(this)).a(getContext());
        if (charSequenceA == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        k77 k77Var2 = k77VarArr[1];
        mge mgeVar = (mge) this.D0.a(this);
        CharSequence charSequenceA2 = mgeVar != null ? mgeVar.a(layoutInflater.getContext()) : null;
        k77 k77Var3 = k77VarArr[2];
        return new b6d(this, charSequenceA, charSequenceA2, (ArrayList) this.E0.a(this), layoutInflater.getContext());
    }

    public SettingsAvatarBottomSheet() {
        super(null);
        this.C0 = new jr(mge.class, "title");
        this.D0 = new jr(mge.class, null, "description");
        this.E0 = new jr(ArrayList.class, new ArrayList(), "buttons");
        this.F0 = new jr(Boolean.class, Boolean.FALSE, "callback_sent");
    }
}
