package com.carpet.trencher.addition;

import carpet.api.settings.Rule;
import static carpet.api.settings.RuleCategory.*;

public class CarpetTrencherAdditionSettings {

    public static final String CTA = "CTA";

    @Rule(
            categories = {CTA, FEATURE, TNT}
    )
    public static boolean preventExtremeTntMomentum = false;

    @Rule(
            categories = {CTA, FEATURE, TNT}
    )
    public static double tntInitialXVelocity = -1;

    @Rule(
            categories = {CTA, FEATURE}
    )
    public static boolean waterWallAmethystProtection = false;

    @Rule(
            categories = {CTA, FEATURE}
    )
    public static boolean waterWallLavaProtection = false;

    @Rule(
            options = {"-1", "0.7", "1.3"},
            strict = false,
            categories = {CTA, FEATURE, TNT}
    )
    public static double explosionRayInit = -1;

    @Rule(
            categories = {CTA, TNT, OPTIMIZATION}
    )
    public static boolean optimizeTntPushEntity = false;

    @Rule(
            categories = {CTA, TNT, OPTIMIZATION}
    )
    public static boolean optimizeExplosionItems = false;

    @Rule(
            categories = {CTA, FEATURE}
    )
    public static boolean anvilWallProtection = false;

    //? if >= 26.4 {
    /*
    @Rule(
            categories = {CTA, FEATURE}
    )
    public static boolean waterWallBlueIceProtection = false;
    */
    //? }
}