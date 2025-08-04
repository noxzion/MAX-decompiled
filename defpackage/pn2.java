package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class pn2 extends ibe {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn2(dfa dfaVar, int i) {
        super(dfaVar);
        this.o = i;
    }

    @Override // defpackage.ibe
    public short N() {
        switch (this.o) {
            case 0:
                return dfa.j2.a;
            case 1:
                jk9 jk9Var = dfa.c;
                return (short) 75;
            case 2:
                jk9 jk9Var2 = dfa.c;
                return (short) 55;
            case 3:
                jk9 jk9Var3 = dfa.c;
                return (short) 53;
            case 4:
                jk9 jk9Var4 = dfa.c;
                return (short) 22;
            case 5:
            case 6:
            case 13:
            case 18:
            case 19:
            case 20:
            case 23:
            case 28:
            default:
                return super.N();
            case 7:
                jk9 jk9Var5 = dfa.c;
                return (short) 36;
            case 8:
                jk9 jk9Var6 = dfa.c;
                return (short) 39;
            case 9:
                jk9 jk9Var7 = dfa.c;
                return (short) 35;
            case 10:
                jk9 jk9Var8 = dfa.c;
                return (short) 34;
            case 11:
                return dfa.h2.a;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return dfa.g2.a;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                jk9 jk9Var9 = dfa.c;
                return (short) 88;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                jk9 jk9Var10 = dfa.c;
                return (short) 87;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                jk9 jk9Var11 = dfa.c;
                return (short) 124;
            case LangUtils.HASH_SEED /* 17 */:
                jk9 jk9Var12 = dfa.c;
                return (short) 179;
            case 21:
                jk9 jk9Var13 = dfa.c;
                return (short) 71;
            case 22:
                jk9 jk9Var14 = dfa.c;
                return (short) 181;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                jk9 jk9Var15 = dfa.c;
                return (short) 178;
            case 25:
                jk9 jk9Var16 = dfa.c;
                return (short) 73;
            case 26:
                jk9 jk9Var17 = dfa.c;
                return (short) 72;
            case 27:
                jk9 jk9Var18 = dfa.c;
                return (short) 118;
            case 29:
                jk9 jk9Var19 = dfa.c;
                return (short) 70;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2() {
        super((dfa) null);
        this.o = 15;
        g(1, NewHtcHomeBadger.COUNT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, int i) {
        super((dfa) null);
        this.o = 8;
        n(j, "contactId");
        g(50, NewHtcHomeBadger.COUNT);
        if (i != 0) {
            g(i, "from");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, int i, byte b) {
        super((dfa) null);
        this.o = i;
        switch (i) {
            case 26:
                super((dfa) null);
                if (j != 0) {
                    n(j, ApiProtocol.PARAM_CHAT_ID);
                    break;
                }
                break;
            default:
                n(j, "fileId");
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, int i, String str, boolean z, String str2, HashMap map, String str3, String str4, d10 d10Var, Long l, boolean z2, long j2) {
        String str5;
        super((dfa) null);
        this.o = 2;
        n(j, ApiProtocol.PARAM_CHAT_ID);
        if (i != 0) {
            if (i == 1) {
                str5 = "UNKNOWN";
            } else if (i == 2) {
                str5 = "PUBLIC";
            } else {
                if (i != 3) {
                    throw null;
                }
                str5 = "PRIVATE";
            }
            s("access", str5);
        }
        if (!r1g.p(str)) {
            s("link", str);
        }
        if (z) {
            d("revokePrivateLink", true);
        }
        if (str2 != null) {
            s("description", str2);
        }
        if (map != null && map.size() > 0) {
            p("options", map);
        }
        if (str3 != null) {
            s("theme", str3);
        }
        if (str4 != null) {
            s("photoToken", str4);
        }
        if (d10Var != null) {
            p("crop", d10Var.a());
        }
        if (l != null) {
            ((HashMap) this.b).put("pinMessageId", l);
            if (z2) {
                d("notifyPin", true);
            }
        }
        if (j2 != 0) {
            n(j2, "changeOwnerId");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, List list) {
        super((dfa) null);
        this.o = 21;
        n(j, ApiProtocol.PARAM_CHAT_ID);
        h("messageIds", list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(String str, long j, ra3 ra3Var, boolean z) {
        super((dfa) null);
        this.o = 4;
        if (!r1g.p(str)) {
            s("pushToken", str);
        }
        if (j > 0) {
            n(j, "pushOptions");
        }
        if (ra3Var != null) {
            yr yrVar = new yr(4);
            String str2 = ra3Var.a;
            if (str2 != null) {
                yrVar.put("hash", str2);
            }
            Map map = ra3Var.c;
            if (map != null) {
                Map map2 = map.isEmpty() ^ true ? map : null;
                if (map2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map2.size()));
                    for (Map.Entry entry : map2.entrySet()) {
                        Object key = entry.getKey();
                        tn2 tn2Var = (tn2) entry.getValue();
                        tn2Var.getClass();
                        yr yrVar2 = new yr(0);
                        yrVar2.put("dontDisturbUntil", Long.valueOf(tn2Var.b));
                        Long l = tn2Var.c;
                        if (l != null) {
                            yrVar2.put("favIndex", l);
                        }
                        List list = tn2Var.a;
                        if (list != null && !list.isEmpty()) {
                            yrVar2.put("sound", Boolean.valueOf(list.contains(mj2.SOUND)));
                            yrVar2.put("vibr", Boolean.valueOf(list.contains(mj2.VIBRATION)));
                            yrVar2.put("led", Boolean.valueOf(list.contains(mj2.LED)));
                        } else {
                            Boolean bool = Boolean.FALSE;
                            yrVar2.put("sound", bool);
                            yrVar2.put("vibr", bool);
                            yrVar2.put("led", bool);
                        }
                        linkedHashMap.put(key, yrVar2);
                    }
                    yrVar.put("chats", linkedHashMap);
                }
            }
            gze gzeVar = ra3Var.d;
            if (gzeVar != null) {
                yr yrVar3 = new yr(0);
                Boolean bool2 = gzeVar.a;
                if (bool2 != null) {
                    yrVar3.put("PUSH_NEW_CONTACTS", bool2);
                }
                Long l2 = gzeVar.b;
                if (l2 != null) {
                    yrVar3.put("DONT_DISTURB_UNTIL", l2);
                }
                String str3 = gzeVar.c;
                if (str3 != null) {
                    yrVar3.put("DIALOGS_PUSH_NOTIFICATION", str3);
                }
                String str4 = gzeVar.d;
                if (str4 != null) {
                    yrVar3.put("CHATS_PUSH_NOTIFICATION", str4);
                }
                String str5 = gzeVar.e;
                if (str5 != null) {
                    yrVar3.put("PUSH_SOUND", str5);
                }
                String str6 = gzeVar.f;
                if (str6 != null) {
                    yrVar3.put("DIALOGS_PUSH_SOUND", str6);
                }
                String str7 = gzeVar.g;
                if (str7 != null) {
                    yrVar3.put("CHATS_PUSH_SOUND", str7);
                }
                Boolean bool3 = gzeVar.h;
                if (bool3 != null) {
                    yrVar3.put("HIDDEN", bool3);
                }
                Integer num = gzeVar.i;
                if (num != null) {
                    yrVar3.put("LED", num);
                }
                Integer num2 = gzeVar.j;
                if (num2 != null) {
                    yrVar3.put("DIALOGS_LED", num2);
                }
                Integer num3 = gzeVar.k;
                if (num3 != null) {
                    yrVar3.put("CHATS_LED", num3);
                }
                Boolean bool4 = gzeVar.l;
                if (bool4 != null) {
                    yrVar3.put("VIBR", bool4);
                }
                Boolean bool5 = gzeVar.m;
                if (bool5 != null) {
                    yrVar3.put("DIALOGS_VIBR", bool5);
                }
                Boolean bool6 = gzeVar.n;
                if (bool6 != null) {
                    yrVar3.put("CHATS_VIBR", bool6);
                }
                int i = gzeVar.p;
                if (i != 0) {
                    yrVar3.put("INCOMING_CALL", sxe.k(i));
                }
                int i2 = gzeVar.o;
                if (i2 != 0) {
                    yrVar3.put("CHATS_INVITE", sxe.k(i2));
                }
                fze fzeVar = gzeVar.q;
                if (fzeVar != null) {
                    yrVar3.put("INACTIVE_TTL", fzeVar.a);
                }
                int i3 = gzeVar.r;
                if (i3 != 0) {
                    yrVar3.put("M_CALL_PUSH_NOTIFICATION", sxe.j(i3));
                }
                int i4 = gzeVar.s;
                if (i4 != 0) {
                    yrVar3.put("SUGGEST_STICKERS", sxe.l(i4));
                }
                Boolean bool7 = gzeVar.t;
                if (bool7 != null) {
                    yrVar3.put("AUDIO_TRANSCRIPTION_ENABLED", bool7);
                }
                Boolean bool8 = gzeVar.u;
                if (bool8 != null) {
                    yrVar3.put("SAFE_MODE", bool8);
                }
                int i5 = gzeVar.v;
                if (i5 != 0) {
                    yrVar3.put("SEARCH_BY_PHONE", sxe.k(i5));
                }
                yrVar.put("user", yrVar3);
            }
            u72 u72Var = ra3Var.e;
            if (u72Var != null) {
                yrVar.put("chatFolders", jjd.h(new wia("ALL_FILTER_EXCLUDE", o23.s0(u72Var.a)), new wia("FOLDERS", o23.s0(u72Var.b))));
            }
            p("settings", yrVar);
        }
        if (z) {
            d("reset", z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, long j2, String str, zy zyVar, ArrayList arrayList, nd4 nd4Var) {
        super(dfa.c1);
        this.o = 20;
        n(j, ApiProtocol.PARAM_CHAT_ID);
        n(j2, "messageId");
        if (str != null) {
            s("text", str);
        }
        if (zyVar != null) {
            h("attachments", zyVar);
        }
        if (arrayList != null) {
            h("elements", arrayList);
        }
        if (nd4Var != null) {
            p("delayedAttributes", nd4Var.a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long[] jArr) {
        super(dfa.L0);
        this.o = 6;
        i("contactIds", jArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn2(long j, long j2, xga xgaVar, Boolean bool, long j3) {
        super(dfa.a1);
        this.o = 28;
        if (j != 0) {
            n(j, ApiProtocol.PARAM_CHAT_ID);
        }
        if (j2 != 0) {
            n(j2, "userId");
        }
        p("message", xgaVar.a());
        if (bool != null) {
            ((HashMap) this.b).put("notify", bool);
        }
        if (j3 != 0) {
            n(j3, "lastKnownDraftTime");
        }
    }
}
