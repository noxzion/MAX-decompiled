package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import com.google.android.material.ComGoogleAndroidMaterialR$style;
import defpackage.ar3;
import defpackage.cic;
import defpackage.d16;
import defpackage.ov7;
import defpackage.pc;
import defpackage.zkc;
import ru.ok.messages.views.dialogs.FrgDlgPermissions;

/* loaded from: classes2.dex */
public class FrgDlgPermissions extends FrgDlgBase {
    public static final int K1 = cic.b3;
    public static final int L1 = cic.G;
    public boolean J1;

    public static FrgDlgPermissions o1(String[] strArr, int i, int i2, int i3, boolean z) {
        FrgDlgPermissions frgDlgPermissions = new FrgDlgPermissions();
        Bundle bundle = new Bundle();
        bundle.putStringArray("ru.ok.tamtam.extra.PERMISSIONS", strArr);
        bundle.putInt("ru.ok.tamtam.extra.POSITIVE_BUTTON", i3);
        bundle.putInt("ru.ok.tamtam.extra.TITLE", i);
        bundle.putInt("ru.ok.tamtam.extra.CONTENT", i2);
        bundle.putBoolean("ru.ok.tamtam.extra.MODE_SETTINGS", z);
        frgDlgPermissions.Y0(bundle);
        return frgDlgPermissions;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        Bundle bundleU0 = U0();
        this.J1 = bundleU0.getBoolean("ru.ok.tamtam.extra.MODE_SETTINGS");
        int i = bundleU0.getInt("ru.ok.tamtam.extra.CONTENT");
        int i2 = bundleU0.getInt("ru.ok.tamtam.extra.TITLE", K1);
        int i3 = bundleU0.getInt("ru.ok.tamtam.extra.POSITIVE_BUTTON", L1);
        ov7 ov7Var = new ov7(new ar3(V0(), ComGoogleAndroidMaterialR$style.Theme_MaterialComponents));
        pc pcVar = ov7Var.a;
        pcVar.d = pcVar.a.getText(i2);
        ov7Var.b(i);
        final int i4 = 0;
        ov7 ov7VarD = ov7Var.d(i3, new DialogInterface.OnClickListener(this) { // from class: c16
            public final /* synthetic */ FrgDlgPermissions b;

            {
                this.b = this;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                FrgDlgPermissions frgDlgPermissions = this.b;
                switch (i4) {
                    case 0:
                        if (!frgDlgPermissions.J1) {
                            if (!frgDlgPermissions.U0().getBoolean("use.result.api", false)) {
                                String[] stringArray = frgDlgPermissions.U0().getStringArray("ru.ok.tamtam.extra.PERMISSIONS");
                                a aVarJ0 = frgDlgPermissions.j0(true);
                                if (aVarJ0 == null) {
                                    b bVarC0 = frgDlgPermissions.c0();
                                    if (bVarC0 != null) {
                                        int iK0 = frgDlgPermissions.k0();
                                        String[] strArr = urd.c;
                                        d8.B(bVarC0, stringArray, iK0);
                                        urd.L(urd.u(bVarC0), stringArray);
                                        break;
                                    }
                                } else {
                                    urd.I(aVarJ0, stringArray, frgDlgPermissions.k0());
                                    break;
                                }
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("dialog:permissions:result", true);
                                frgDlgPermissions.g0().e0(frgDlgPermissions.P0, bundle);
                                break;
                            }
                        } else {
                            LayoutInflater.Factory factoryC0 = frgDlgPermissions.c0();
                            if (factoryC0 instanceof d16) {
                                ((d16) factoryC0).x();
                            }
                            zkc zkcVar = frgDlgPermissions.M0;
                            if (zkcVar instanceof d16) {
                                ((d16) zkcVar).x();
                                break;
                            }
                        }
                        break;
                    default:
                        int i6 = FrgDlgPermissions.K1;
                        b bVarC02 = frgDlgPermissions.c0();
                        if (bVarC02 != null) {
                            String[] strArr2 = urd.c;
                            bVarC02.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", bVarC02.getPackageName(), null)));
                        }
                        LayoutInflater.Factory factoryC02 = frgDlgPermissions.c0();
                        if (factoryC02 instanceof d16) {
                            ((d16) factoryC02).u();
                        }
                        zkc zkcVar2 = frgDlgPermissions.M0;
                        if (zkcVar2 instanceof d16) {
                            ((d16) zkcVar2).u();
                            break;
                        }
                        break;
                }
            }
        });
        pc pcVar2 = ov7VarD.a;
        pcVar2.m = false;
        if (this.J1) {
            int i5 = cic.W1;
            final int i6 = 1;
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener(this) { // from class: c16
                public final /* synthetic */ FrgDlgPermissions b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i52) {
                    FrgDlgPermissions frgDlgPermissions = this.b;
                    switch (i6) {
                        case 0:
                            if (!frgDlgPermissions.J1) {
                                if (!frgDlgPermissions.U0().getBoolean("use.result.api", false)) {
                                    String[] stringArray = frgDlgPermissions.U0().getStringArray("ru.ok.tamtam.extra.PERMISSIONS");
                                    a aVarJ0 = frgDlgPermissions.j0(true);
                                    if (aVarJ0 == null) {
                                        b bVarC0 = frgDlgPermissions.c0();
                                        if (bVarC0 != null) {
                                            int iK0 = frgDlgPermissions.k0();
                                            String[] strArr = urd.c;
                                            d8.B(bVarC0, stringArray, iK0);
                                            urd.L(urd.u(bVarC0), stringArray);
                                            break;
                                        }
                                    } else {
                                        urd.I(aVarJ0, stringArray, frgDlgPermissions.k0());
                                        break;
                                    }
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("dialog:permissions:result", true);
                                    frgDlgPermissions.g0().e0(frgDlgPermissions.P0, bundle);
                                    break;
                                }
                            } else {
                                LayoutInflater.Factory factoryC0 = frgDlgPermissions.c0();
                                if (factoryC0 instanceof d16) {
                                    ((d16) factoryC0).x();
                                }
                                zkc zkcVar = frgDlgPermissions.M0;
                                if (zkcVar instanceof d16) {
                                    ((d16) zkcVar).x();
                                    break;
                                }
                            }
                            break;
                        default:
                            int i62 = FrgDlgPermissions.K1;
                            b bVarC02 = frgDlgPermissions.c0();
                            if (bVarC02 != null) {
                                String[] strArr2 = urd.c;
                                bVarC02.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", bVarC02.getPackageName(), null)));
                            }
                            LayoutInflater.Factory factoryC02 = frgDlgPermissions.c0();
                            if (factoryC02 instanceof d16) {
                                ((d16) factoryC02).u();
                            }
                            zkc zkcVar2 = frgDlgPermissions.M0;
                            if (zkcVar2 instanceof d16) {
                                ((d16) zkcVar2).u();
                                break;
                            }
                            break;
                    }
                }
            };
            pcVar2.k = pcVar2.a.getText(i5);
            pcVar2.l = onClickListener;
        }
        return ov7VarD.create();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        LayoutInflater.Factory factoryC0 = c0();
        if (factoryC0 instanceof d16) {
            ((d16) factoryC0).d();
        }
        zkc zkcVar = this.M0;
        if (zkcVar instanceof d16) {
            ((d16) zkcVar).d();
        }
    }
}
