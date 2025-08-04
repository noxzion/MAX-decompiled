package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import one.me.profile.ProfileScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class oeb implements View.OnClickListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ncb b;
    public final /* synthetic */ seb c;

    public /* synthetic */ oeb(ncb ncbVar, seb sebVar) {
        this.b = ncbVar;
        this.c = sebVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                icb icbVar = (icb) this.b;
                ProfileScreen profileScreen = (ProfileScreen) this.c.X;
                profileScreen.getClass();
                StringBuilder sb = new StringBuilder("ID #");
                long j = icbVar.a;
                String strK = wn6.k(sb, j, " скопирован в буфер обмена");
                ((ClipboardManager) profileScreen.requireActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(strK, String.valueOf(j)));
                hba hbaVar = (hba) i6b.a.getAccessor().d(hba.class).getValue();
                hbaVar.i(strK);
                hbaVar.e(2);
                hbaVar.j();
                break;
            default:
                long j2 = ((fcb) this.b).a.a;
                ((ProfileScreen) this.c.X).getClass();
                kdb.c.a2(j2);
                break;
        }
    }

    public /* synthetic */ oeb(seb sebVar, ncb ncbVar) {
        this.c = sebVar;
        this.b = ncbVar;
    }
}
