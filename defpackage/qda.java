package defpackage;

/* loaded from: classes2.dex */
public final class qda implements pda {
    public static final qda a = new qda();
    public static final y3 b = new y3(-48049, 1895825407);
    public static final nd0 c = new nd0(new md0(-24822, -10742, -15921907, -14803426, -3259817, -1, 402653183, 402653183, -15263716, -16745729, -13908412), new td0(-14803164, -15263716, -14803164), -11316136, -1559425779, 1376587021, -14342611, -15263976, -15263716, -15263716, -14803164, -14342611);
    public static final ib6 d = new ib6(new gb6(new int[]{-7436801, -11664148}, new int[]{872415231, 16777215}, new int[]{-16737808, -16239405}, new int[]{-1879048193, 184549375, 16777215}, new int[]{-16730638, -16749913}), new mb6(new int[]{1513500, -15263716}, new int[]{1513500, -15263716}), new hb6(new int[]{-7526200, -8633606, -16745729, -10445589}, new int[]{1720527048, 1719419642, 1711307519, 1717607659}, new int[]{-6803754, -7710981, -15432193, -9263122}), new jb6(new int[]{-15921907, -1207104243, 855309}), new kb6(new int[]{872415231, 16777215}, new int[]{1308622847, 184549375, 16777215}), new lb6(-15921907, -15921907, -48049, -48049, -16745729, -16745729, -1, -1), new nb6(536870911, 536870911, new int[]{1513500, 1712789532, -870901732}, new int[]{1513500, 1712789532, -870901732}));
    public static final yn6 e = new yn6(new do6(new eo6(-8553089), 1728053247, -1543503873), -15987442, -3259817, -16745729, -13908412, -855638017, 1207959551, 1895825407, 1207959551);
    public static final ord f = new ord(new nrd(-42910, -3815995, -13882324, -16751924, 2047675661, 352321535, 1713249822, 1712131341, 536870911, 536870911, 536870911, 536870911, 536870911, 536870911, 856493325, 536870911, 1895825407, 536870911), new prd(-1559491314, 2062018535, -2050532510, -1728021761, -1554468242, -1548240711), new qrd(-4508355, -16751924, -4473925, 1207959551, 1207959551, 1207959551, 1207959551, 1207959551, 1207959551, 1207959551));
    public static final r0e g = new r0e(-855638017, -48049, -13908412, 1895825407, 16777215, -14803164, 16777215, 16777215, 436997390, 536870911, 268435455);
    public static final cfe h = new cfe(-15987442, -3259817, -16745729, -13908412, -855638017, 1895825407, -1107296257, 1207959551);
    public static final n1f i = new n1f(new o1f(-5616385, -13092609, -12940805, -10285313), new m1f());

    @Override // defpackage.pda
    public final jo2 a() {
        return jk9.b;
    }

    @Override // defpackage.pda
    public final nd0 b() {
        return c;
    }

    @Override // defpackage.pda
    public final ord c() {
        return f;
    }

    @Override // defpackage.pda
    public final ib6 d() {
        return d;
    }

    @Override // defpackage.pda
    public final y3 e() {
        return b;
    }

    @Override // defpackage.pda
    public final n1f f() {
        return i;
    }

    @Override // defpackage.pda
    public final c33 g() {
        return c33.b;
    }

    @Override // defpackage.pda
    public final yn6 getIcon() {
        return e;
    }

    @Override // defpackage.pda
    public final String getName() {
        return "one.me.sdk.design.OneMeThemeDark";
    }

    @Override // defpackage.pda
    public final cfe getText() {
        return h;
    }

    @Override // defpackage.pda
    public final r0e h() {
        return g;
    }

    @Override // defpackage.pda
    public final int i(int i2) {
        if (i2 == olb.global_accent_themed) {
            return -16745729;
        }
        int i3 = -48049;
        if (i2 != olb.global_accent_red) {
            if (i2 != olb.global_accent_secondary) {
                if (i2 != olb.global_background_contrastFloating) {
                    if (i2 == olb.global_background_contrastFloatingSecondary) {
                        return -1184014;
                    }
                    if (i2 == olb.global_background_neutralFloating) {
                        return -11316136;
                    }
                    if (i2 == olb.global_background_overlay) {
                        return -1559425779;
                    }
                    if (i2 == olb.global_background_overlaySecondary) {
                        return -1728053248;
                    }
                    if (i2 == olb.global_background_overlayStatic) {
                        return 1376587021;
                    }
                    int i4 = -14342611;
                    if (i2 != olb.global_background_surfaceCard) {
                        if (i2 == olb.global_background_surfaceFloating) {
                            return -15263976;
                        }
                        int i5 = -15263716;
                        if (i2 != olb.global_background_surfaceGround && i2 != olb.global_background_surfacePrimary) {
                            i5 = -14803164;
                            if (i2 != olb.global_background_surfaceSecondary) {
                                if (i2 != olb.global_background_surfaceTertiary) {
                                    if (i2 == olb.global_background_transparent) {
                                        return 0;
                                    }
                                    int i6 = olb.global_background_accent_attentionPrimary;
                                    nd0 nd0Var = c;
                                    md0 md0Var = nd0Var.a;
                                    if (i2 == i6) {
                                        return md0Var.a;
                                    }
                                    if (i2 == olb.global_background_accent_attentionSecondary) {
                                        return md0Var.b;
                                    }
                                    if (i2 == olb.global_background_accent_contrastStatic) {
                                        md0Var.getClass();
                                    } else {
                                        if (i2 == olb.global_background_accent_contrast) {
                                            return md0Var.c;
                                        }
                                        if (i2 == olb.global_background_accent_contrastSecondary) {
                                            return md0Var.d;
                                        }
                                        if (i2 == olb.global_background_accent_negative) {
                                            return md0Var.e;
                                        }
                                        if (i2 == olb.global_background_accent_neutral) {
                                            return md0Var.f;
                                        }
                                        if (i2 == olb.global_background_accent_neutralFade) {
                                            return md0Var.g;
                                        }
                                        if (i2 == olb.global_background_accent_neutralFadeSecondary) {
                                            return md0Var.h;
                                        }
                                        if (i2 == olb.global_background_accent_neutralStatic) {
                                            return md0Var.i;
                                        }
                                        if (i2 == olb.global_background_accent_neutralThemed) {
                                            return md0Var.j;
                                        }
                                        if (i2 == olb.global_background_accent_positive) {
                                            return md0Var.k;
                                        }
                                        if (i2 == olb.global_background_accent_themed) {
                                            md0Var.getClass();
                                            return -16745729;
                                        }
                                        int i7 = olb.global_background_local_tabBarPrimary;
                                        td0 td0Var = nd0Var.b;
                                        if (i2 == i7) {
                                            return td0Var.a;
                                        }
                                        if (i2 == olb.global_background_local_chipsActive) {
                                            td0Var.getClass();
                                            return -16745729;
                                        }
                                        if (i2 == olb.global_background_local_chipsDefault) {
                                            td0Var.getClass();
                                            return -592138;
                                        }
                                        if (i2 == olb.global_background_local_topBarPrimary) {
                                            return td0Var.b;
                                        }
                                        if (i2 == olb.global_background_local_topBarSecondary) {
                                            return td0Var.c;
                                        }
                                        i4 = -15987442;
                                        if (i2 != olb.global_icon_contrast) {
                                            if (i2 != olb.global_icon_contrastStatic) {
                                                if (i2 != olb.global_icon_negative) {
                                                    if (i2 == olb.global_icon_neutralThemed) {
                                                        return -16745729;
                                                    }
                                                    if (i2 != olb.global_icon_positive) {
                                                        if (i2 != olb.global_icon_primary) {
                                                            if (i2 != olb.global_icon_primaryStatic) {
                                                                if (i2 != olb.global_icon_quaternary) {
                                                                    if (i2 != olb.global_icon_secondary) {
                                                                        if (i2 != olb.global_icon_tertiary) {
                                                                            if (i2 == olb.global_icon_themed) {
                                                                                return -16745729;
                                                                            }
                                                                            int i8 = olb.global_icon_local_verificationSecondary;
                                                                            do6 do6Var = e.a;
                                                                            if (i2 == i8) {
                                                                                return do6Var.b;
                                                                            }
                                                                            if (i2 == olb.global_icon_local_verificationSubhead) {
                                                                                return do6Var.c;
                                                                            }
                                                                            if (i2 == olb.global_icon_local_tabbar_active) {
                                                                                do6Var.a.getClass();
                                                                                return -16745729;
                                                                            }
                                                                            if (i2 == olb.global_icon_local_tabbar_inactive) {
                                                                                return do6Var.a.a;
                                                                            }
                                                                            int i9 = olb.global_states_background_activeContrastStatic;
                                                                            ord ordVar = f;
                                                                            nrd nrdVar = ordVar.a;
                                                                            if (i2 == i9) {
                                                                                nrdVar.getClass();
                                                                                return -1907998;
                                                                            }
                                                                            if (i2 == olb.global_states_background_activeNegative) {
                                                                                return nrdVar.a;
                                                                            }
                                                                            if (i2 == olb.global_states_background_activeNeutral) {
                                                                                return nrdVar.b;
                                                                            }
                                                                            if (i2 == olb.global_states_background_activeNeutralFade) {
                                                                                return nrdVar.c;
                                                                            }
                                                                            if (i2 == olb.global_states_background_activeNeutralThemed) {
                                                                                return nrdVar.d;
                                                                            }
                                                                            if (i2 == olb.global_states_background_activeOverlayStatic) {
                                                                                return nrdVar.e;
                                                                            }
                                                                            if (i2 != olb.global_states_background_activeThemed) {
                                                                                if (i2 == olb.global_states_background_activeTransparent) {
                                                                                    return nrdVar.f;
                                                                                }
                                                                                if (i2 == olb.global_states_background_activeTransparentSecondaryStatic) {
                                                                                    nrdVar.getClass();
                                                                                } else {
                                                                                    if (i2 == olb.global_states_background_disabledCard) {
                                                                                        return nrdVar.g;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledContrast) {
                                                                                        return nrdVar.h;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledContrastStatic) {
                                                                                        return nrdVar.i;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledNegative) {
                                                                                        return nrdVar.j;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledNeutral) {
                                                                                        return nrdVar.k;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledNeutralFade) {
                                                                                        return nrdVar.l;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledNeutralStatic) {
                                                                                        return nrdVar.m;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledNeutralThemed) {
                                                                                        return nrdVar.n;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledOverlayStatic) {
                                                                                        return nrdVar.o;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledPositive) {
                                                                                        return nrdVar.p;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledSecondary) {
                                                                                        return nrdVar.q;
                                                                                    }
                                                                                    if (i2 == olb.global_states_background_disabledThemed) {
                                                                                        return nrdVar.r;
                                                                                    }
                                                                                    int i10 = olb.global_states_icon_disabledContrast;
                                                                                    prd prdVar = ordVar.b;
                                                                                    if (i2 == i10) {
                                                                                        return prdVar.a;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledContrastStatic) {
                                                                                        return prdVar.b;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledNegative) {
                                                                                        return prdVar.c;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledNeutralThemed) {
                                                                                        return prdVar.d;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledPositive) {
                                                                                        return prdVar.e;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledPrimary) {
                                                                                        return prdVar.f;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledPrimaryStatic) {
                                                                                        prdVar.getClass();
                                                                                        return -1552977290;
                                                                                    }
                                                                                    if (i2 == olb.global_states_icon_disabledThemed) {
                                                                                        prdVar.getClass();
                                                                                        return -1728021761;
                                                                                    }
                                                                                    int i11 = olb.global_states_text_activeContrastStatic;
                                                                                    qrd qrdVar = ordVar.c;
                                                                                    if (i2 == i11) {
                                                                                        qrdVar.getClass();
                                                                                        return -4473925;
                                                                                    }
                                                                                    if (i2 == olb.global_states_text_activeNegative) {
                                                                                        return qrdVar.a;
                                                                                    }
                                                                                    if (i2 == olb.global_states_text_activeNeutralThemed) {
                                                                                        return qrdVar.b;
                                                                                    }
                                                                                    if (i2 == olb.global_states_text_activePrimary) {
                                                                                        return qrdVar.c;
                                                                                    }
                                                                                    if (i2 == olb.global_states_text_activeThemed) {
                                                                                        qrdVar.getClass();
                                                                                    } else {
                                                                                        if (i2 == olb.global_states_text_disabledContrast) {
                                                                                            return qrdVar.d;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledContrastStatic) {
                                                                                            return qrdVar.e;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledNegative) {
                                                                                            return qrdVar.f;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledNeutralThemed) {
                                                                                            return qrdVar.g;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledPrimary) {
                                                                                            return qrdVar.h;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledPrimaryStatic) {
                                                                                            return qrdVar.i;
                                                                                        }
                                                                                        if (i2 == olb.global_states_text_disabledThemed) {
                                                                                            return qrdVar.j;
                                                                                        }
                                                                                        if (i2 != olb.global_stroke_contrastSecondaryStatic) {
                                                                                            if (i2 != olb.global_stroke_contrastStatic) {
                                                                                                if (i2 != olb.global_stroke_negative) {
                                                                                                    if (i2 != olb.global_stroke_positive) {
                                                                                                        if (i2 != olb.global_stroke_secondary) {
                                                                                                            if (i2 == olb.global_stroke_themed) {
                                                                                                                return -16745729;
                                                                                                            }
                                                                                                            i3 = 16777215;
                                                                                                            if (i2 != olb.global_stroke_transparent) {
                                                                                                                if (i2 != olb.global_stroke_localCarverTabBar) {
                                                                                                                    if (i2 != olb.global_stroke_localTabBarPrimary && i2 != olb.global_stroke_localTopBarPrimary) {
                                                                                                                        if (i2 == olb.global_stroke_separatorContrast) {
                                                                                                                            return 436997390;
                                                                                                                        }
                                                                                                                        if (i2 == olb.global_stroke_separatorPrimary) {
                                                                                                                            return 536870911;
                                                                                                                        }
                                                                                                                        if (i2 == olb.global_stroke_separatorSecondary) {
                                                                                                                            return 268435455;
                                                                                                                        }
                                                                                                                        if (i2 != olb.global_text_contrast) {
                                                                                                                            if (i2 != olb.global_text_contrastStatic) {
                                                                                                                                if (i2 != olb.global_text_negative) {
                                                                                                                                    if (i2 == olb.global_text_neutralThemed) {
                                                                                                                                        return -16745729;
                                                                                                                                    }
                                                                                                                                    if (i2 != olb.global_text_positive) {
                                                                                                                                        if (i2 != olb.global_text_primary) {
                                                                                                                                            if (i2 != olb.global_text_primaryStatic) {
                                                                                                                                                if (i2 != olb.global_text_secondary) {
                                                                                                                                                    if (i2 == olb.global_text_subhead) {
                                                                                                                                                        return -1107296257;
                                                                                                                                                    }
                                                                                                                                                    if (i2 != olb.global_text_tertiary) {
                                                                                                                                                        if (i2 == olb.global_text_themed) {
                                                                                                                                                            return -16745729;
                                                                                                                                                        }
                                                                                                                                                        int i12 = olb.global_vfx_emptyBlock_haloBubble1;
                                                                                                                                                        n1f n1fVar = i;
                                                                                                                                                        o1f o1fVar = n1fVar.a;
                                                                                                                                                        if (i2 == i12) {
                                                                                                                                                            return o1fVar.a;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_vfx_emptyBlock_haloBubble2) {
                                                                                                                                                            return o1fVar.b;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_vfx_emptyBlock_haloBubble3) {
                                                                                                                                                            return o1fVar.c;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_vfx_emptyBlock_haloBubble4) {
                                                                                                                                                            return o1fVar.d;
                                                                                                                                                        }
                                                                                                                                                        int i13 = olb.global_vfx_buttonIconOverlayPlain_elevation1Color;
                                                                                                                                                        m1f m1fVar = n1fVar.b;
                                                                                                                                                        if (i2 == i13) {
                                                                                                                                                            m1fVar.getClass();
                                                                                                                                                            return 520093696;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_vfx_buttonIconOverlayPlain_elevation2Color) {
                                                                                                                                                            m1fVar.getClass();
                                                                                                                                                            return 687865856;
                                                                                                                                                        }
                                                                                                                                                        int i14 = olb.global_chatTheme_common_background_fileType_archiveBadge;
                                                                                                                                                        j53 j53Var = jk9.X;
                                                                                                                                                        b43 b43Var = j53Var.a;
                                                                                                                                                        if (i2 == i14) {
                                                                                                                                                            return b43Var.b.a;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_archiveBkg) {
                                                                                                                                                            return b43Var.b.b;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_archiveElement) {
                                                                                                                                                            return b43Var.b.c;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_background) {
                                                                                                                                                            return b43Var.b.d;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_dataBadge) {
                                                                                                                                                            b43Var.b.getClass();
                                                                                                                                                            return -15697601;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_dataBkg) {
                                                                                                                                                            return b43Var.b.e;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_dataElement) {
                                                                                                                                                            return b43Var.b.f;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_imageBadge) {
                                                                                                                                                            return b43Var.b.g;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_imageBkg) {
                                                                                                                                                            return b43Var.b.h;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_imageElement) {
                                                                                                                                                            return b43Var.b.i;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_musicBadge) {
                                                                                                                                                            return b43Var.b.j;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_musicBkg) {
                                                                                                                                                            return b43Var.b.k;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_musicElement) {
                                                                                                                                                            return b43Var.b.l;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_presentationBadge) {
                                                                                                                                                            b43Var.b.getClass();
                                                                                                                                                            return -6543440;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_presentationBkg) {
                                                                                                                                                            return b43Var.b.m;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_presentationElement) {
                                                                                                                                                            return b43Var.b.n;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_programBadge) {
                                                                                                                                                            return b43Var.b.o;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_programBkg) {
                                                                                                                                                            return b43Var.b.p;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_programElement) {
                                                                                                                                                            return b43Var.b.q;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_textBadge) {
                                                                                                                                                            b43Var.b.getClass();
                                                                                                                                                            return -14983490;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_textBkg) {
                                                                                                                                                            return b43Var.b.r;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_textElement) {
                                                                                                                                                            return b43Var.b.s;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_unknownBadge) {
                                                                                                                                                            b43Var.b.getClass();
                                                                                                                                                            return -15757630;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_unknownBkg) {
                                                                                                                                                            return b43Var.b.t;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_unknownElement) {
                                                                                                                                                            return b43Var.b.u;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_videoBadge) {
                                                                                                                                                            return b43Var.b.v;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_videoBkg) {
                                                                                                                                                            return b43Var.b.w;
                                                                                                                                                        }
                                                                                                                                                        if (i2 == olb.global_chatTheme_common_background_fileType_videoElement) {
                                                                                                                                                            return b43Var.b.x;
                                                                                                                                                        }
                                                                                                                                                        if (i2 != olb.global_chatTheme_common_text_fileType) {
                                                                                                                                                            throw new IllegalArgumentException(wn6.h(i2, "Unknown attr res passed "));
                                                                                                                                                        }
                                                                                                                                                        j53Var.b.getClass();
                                                                                                                                                        return -520093697;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return 1308622847;
                                                                            }
                                                                            nrdVar.getClass();
                                                                            return -16751924;
                                                                        }
                                                                    }
                                                                }
                                                                return 1207959551;
                                                            }
                                                        }
                                                        return -855638017;
                                                    }
                                                    return -13908412;
                                                }
                                                return -3259817;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return i5;
                    }
                    return i4;
                }
                return -1;
            }
            return 1895825407;
        }
        return i3;
    }
}
