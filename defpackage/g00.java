package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.Map;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.views.dialogs.FrgDlgAudioTracksPicker;
import ru.ok.messages.views.dialogs.FrgDlgStopLiveLocation;
import ru.ok.messages.views.dialogs.LoadMediaDialog;
import ru.ok.messages.views.dialogs.VideoQualityPickerDialog;

/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g00(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int iIntValue;
        vo8 vo8Var;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                Context context = (Context) obj;
                ArrayList arrayList = swb.d;
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    break;
                } catch (Exception e) {
                    udd.s("swb", e.getMessage(), e);
                    return;
                }
            case 1:
                FrgDlgAudioTracksPicker frgDlgAudioTracksPicker = (FrgDlgAudioTracksPicker) obj;
                a aVar = frgDlgAudioTracksPicker.M0;
                FrgAttachVideo frgAttachVideo = (FrgAttachVideo) (aVar != null ? FrgAttachVideo.class.cast(aVar) : FrgAttachVideo.class.cast(frgDlgAudioTracksPicker.c0()));
                ooe ooeVar = (ooe) frgDlgAudioTracksPicker.J1.get(i);
                frgAttachVideo.getClass();
                udd.p("ru.ok.messages.media.attaches.fragments.FrgAttachVideo", "onAudioTrackSelected %s", ooeVar);
                fd9 fd9Var = frgAttachVideo.R1;
                if (fd9Var != null) {
                    udd.p("fd9", "selectAudioTrack %s", ooeVar);
                    if (fd9Var.b2()) {
                        o10 o10Var = fd9Var.C0;
                        if (o10Var != null && (vo8Var = fd9Var.B0) != null) {
                            int i2 = ooeVar.x0;
                            to8 to8Var = fd9Var.w0;
                            to8Var.getClass();
                            to8Var.t(vo8Var, o10Var.q, new a45(i2, ooeVar.w0, 5));
                        }
                        al7 al7Var = (al7) fd9Var.c;
                        if (al7Var.f != null) {
                            n35 n35Var = al7Var.b;
                            n35Var.getClass();
                            udd.p("n35", "selectAudioTrack: %s", ooeVar);
                            n35.u();
                            ooe ooeVar2 = ooe.y0;
                            kv2 kv2Var = n35Var.b;
                            ac4 ac4Var = (ac4) kv2Var.a;
                            if (ooeVar == ooeVar2) {
                                bu7 bu7Var = ac4Var.c;
                                if (bu7Var != null && (iIntValue = ((Integer) kv2Var.k(bu7Var).second).intValue()) >= 0) {
                                    ob4 ob4VarB = ac4Var.b();
                                    SparseArray sparseArray = ob4VarB.M;
                                    Map map = (Map) sparseArray.get(iIntValue);
                                    if (map != null && !map.isEmpty()) {
                                        sparseArray.remove(iIntValue);
                                    }
                                    ac4Var.h(ob4VarB);
                                }
                            } else {
                                bu7 bu7Var2 = ac4Var.c;
                                if (bu7Var2 != null) {
                                    pb4 pb4Var = new pb4(ooeVar.w0, 0, new int[]{ooeVar.x0});
                                    voe[] voeVarArr = bu7Var2.c;
                                    int i3 = ooeVar.Z;
                                    voe voeVar = voeVarArr[i3];
                                    ob4 ob4VarB2 = ac4Var.b();
                                    ob4VarB2.e(i3, voeVar, pb4Var);
                                    ac4Var.h(ob4VarB2);
                                }
                            }
                        }
                    }
                }
                frgDlgAudioTracksPicker.g1(false, false);
                break;
            case 2:
                ((FrgDlgStopLiveLocation) obj).g1(false, false);
                break;
            case 3:
                LoadMediaDialog loadMediaDialog = (LoadMediaDialog) obj;
                a aVarJ0 = loadMediaDialog.j0(true);
                if (aVarJ0 != null) {
                    Intent intent = new Intent();
                    intent.putExtra("ru.ok.tamtam.extra.SETTING_ID", loadMediaDialog.U0().getInt("ru.ok.tamtam.extra.SETTING_ID"));
                    if (i == 0) {
                        intent.putExtra("ru.ok.tamtam.extra.RESULT_ITEM", 0);
                    } else if (i == 1) {
                        intent.putExtra("ru.ok.tamtam.extra.RESULT_ITEM", 1);
                    } else if (i == 2) {
                        intent.putExtra("ru.ok.tamtam.extra.RESULT_ITEM", -1);
                    }
                    aVarJ0.t0(loadMediaDialog.k0(), -1, intent);
                    break;
                }
                break;
            default:
                ((VideoQualityPickerDialog) obj).p1(u7f.a);
                break;
        }
    }
}
