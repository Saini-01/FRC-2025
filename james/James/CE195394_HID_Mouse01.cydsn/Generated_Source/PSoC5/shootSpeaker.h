/*******************************************************************************
* File Name: shootSpeaker.h  
* Version 2.20
*
* Description:
*  This file contains Pin function prototypes and register defines
*
* Note:
*
********************************************************************************
* Copyright 2008-2015, Cypress Semiconductor Corporation.  All rights reserved.
* You may use this file only in accordance with the license, terms, conditions, 
* disclaimers, and limitations in the end user license agreement accompanying 
* the software package with which this file was provided.
*******************************************************************************/

#if !defined(CY_PINS_shootSpeaker_H) /* Pins shootSpeaker_H */
#define CY_PINS_shootSpeaker_H

#include "cytypes.h"
#include "cyfitter.h"
#include "cypins.h"
#include "shootSpeaker_aliases.h"

/* APIs are not generated for P15[7:6] */
#if !(CY_PSOC5A &&\
	 shootSpeaker__PORT == 15 && ((shootSpeaker__MASK & 0xC0) != 0))


/***************************************
*        Function Prototypes             
***************************************/    

/**
* \addtogroup group_general
* @{
*/
void    shootSpeaker_Write(uint8 value);
void    shootSpeaker_SetDriveMode(uint8 mode);
uint8   shootSpeaker_ReadDataReg(void);
uint8   shootSpeaker_Read(void);
void    shootSpeaker_SetInterruptMode(uint16 position, uint16 mode);
uint8   shootSpeaker_ClearInterrupt(void);
/** @} general */

/***************************************
*           API Constants        
***************************************/
/**
* \addtogroup group_constants
* @{
*/
    /** \addtogroup driveMode Drive mode constants
     * \brief Constants to be passed as "mode" parameter in the shootSpeaker_SetDriveMode() function.
     *  @{
     */
        #define shootSpeaker_DM_ALG_HIZ         PIN_DM_ALG_HIZ
        #define shootSpeaker_DM_DIG_HIZ         PIN_DM_DIG_HIZ
        #define shootSpeaker_DM_RES_UP          PIN_DM_RES_UP
        #define shootSpeaker_DM_RES_DWN         PIN_DM_RES_DWN
        #define shootSpeaker_DM_OD_LO           PIN_DM_OD_LO
        #define shootSpeaker_DM_OD_HI           PIN_DM_OD_HI
        #define shootSpeaker_DM_STRONG          PIN_DM_STRONG
        #define shootSpeaker_DM_RES_UPDWN       PIN_DM_RES_UPDWN
    /** @} driveMode */
/** @} group_constants */
    
/* Digital Port Constants */
#define shootSpeaker_MASK               shootSpeaker__MASK
#define shootSpeaker_SHIFT              shootSpeaker__SHIFT
#define shootSpeaker_WIDTH              1u

/* Interrupt constants */
#if defined(shootSpeaker__INTSTAT)
/**
* \addtogroup group_constants
* @{
*/
    /** \addtogroup intrMode Interrupt constants
     * \brief Constants to be passed as "mode" parameter in shootSpeaker_SetInterruptMode() function.
     *  @{
     */
        #define shootSpeaker_INTR_NONE      (uint16)(0x0000u)
        #define shootSpeaker_INTR_RISING    (uint16)(0x0001u)
        #define shootSpeaker_INTR_FALLING   (uint16)(0x0002u)
        #define shootSpeaker_INTR_BOTH      (uint16)(0x0003u) 
    /** @} intrMode */
/** @} group_constants */

    #define shootSpeaker_INTR_MASK      (0x01u) 
#endif /* (shootSpeaker__INTSTAT) */


/***************************************
*             Registers        
***************************************/

/* Main Port Registers */
/* Pin State */
#define shootSpeaker_PS                     (* (reg8 *) shootSpeaker__PS)
/* Data Register */
#define shootSpeaker_DR                     (* (reg8 *) shootSpeaker__DR)
/* Port Number */
#define shootSpeaker_PRT_NUM                (* (reg8 *) shootSpeaker__PRT) 
/* Connect to Analog Globals */                                                  
#define shootSpeaker_AG                     (* (reg8 *) shootSpeaker__AG)                       
/* Analog MUX bux enable */
#define shootSpeaker_AMUX                   (* (reg8 *) shootSpeaker__AMUX) 
/* Bidirectional Enable */                                                        
#define shootSpeaker_BIE                    (* (reg8 *) shootSpeaker__BIE)
/* Bit-mask for Aliased Register Access */
#define shootSpeaker_BIT_MASK               (* (reg8 *) shootSpeaker__BIT_MASK)
/* Bypass Enable */
#define shootSpeaker_BYP                    (* (reg8 *) shootSpeaker__BYP)
/* Port wide control signals */                                                   
#define shootSpeaker_CTL                    (* (reg8 *) shootSpeaker__CTL)
/* Drive Modes */
#define shootSpeaker_DM0                    (* (reg8 *) shootSpeaker__DM0) 
#define shootSpeaker_DM1                    (* (reg8 *) shootSpeaker__DM1)
#define shootSpeaker_DM2                    (* (reg8 *) shootSpeaker__DM2) 
/* Input Buffer Disable Override */
#define shootSpeaker_INP_DIS                (* (reg8 *) shootSpeaker__INP_DIS)
/* LCD Common or Segment Drive */
#define shootSpeaker_LCD_COM_SEG            (* (reg8 *) shootSpeaker__LCD_COM_SEG)
/* Enable Segment LCD */
#define shootSpeaker_LCD_EN                 (* (reg8 *) shootSpeaker__LCD_EN)
/* Slew Rate Control */
#define shootSpeaker_SLW                    (* (reg8 *) shootSpeaker__SLW)

/* DSI Port Registers */
/* Global DSI Select Register */
#define shootSpeaker_PRTDSI__CAPS_SEL       (* (reg8 *) shootSpeaker__PRTDSI__CAPS_SEL) 
/* Double Sync Enable */
#define shootSpeaker_PRTDSI__DBL_SYNC_IN    (* (reg8 *) shootSpeaker__PRTDSI__DBL_SYNC_IN) 
/* Output Enable Select Drive Strength */
#define shootSpeaker_PRTDSI__OE_SEL0        (* (reg8 *) shootSpeaker__PRTDSI__OE_SEL0) 
#define shootSpeaker_PRTDSI__OE_SEL1        (* (reg8 *) shootSpeaker__PRTDSI__OE_SEL1) 
/* Port Pin Output Select Registers */
#define shootSpeaker_PRTDSI__OUT_SEL0       (* (reg8 *) shootSpeaker__PRTDSI__OUT_SEL0) 
#define shootSpeaker_PRTDSI__OUT_SEL1       (* (reg8 *) shootSpeaker__PRTDSI__OUT_SEL1) 
/* Sync Output Enable Registers */
#define shootSpeaker_PRTDSI__SYNC_OUT       (* (reg8 *) shootSpeaker__PRTDSI__SYNC_OUT) 

/* SIO registers */
#if defined(shootSpeaker__SIO_CFG)
    #define shootSpeaker_SIO_HYST_EN        (* (reg8 *) shootSpeaker__SIO_HYST_EN)
    #define shootSpeaker_SIO_REG_HIFREQ     (* (reg8 *) shootSpeaker__SIO_REG_HIFREQ)
    #define shootSpeaker_SIO_CFG            (* (reg8 *) shootSpeaker__SIO_CFG)
    #define shootSpeaker_SIO_DIFF           (* (reg8 *) shootSpeaker__SIO_DIFF)
#endif /* (shootSpeaker__SIO_CFG) */

/* Interrupt Registers */
#if defined(shootSpeaker__INTSTAT)
    #define shootSpeaker_INTSTAT            (* (reg8 *) shootSpeaker__INTSTAT)
    #define shootSpeaker_SNAP               (* (reg8 *) shootSpeaker__SNAP)
    
	#define shootSpeaker_0_INTTYPE_REG 		(* (reg8 *) shootSpeaker__0__INTTYPE)
#endif /* (shootSpeaker__INTSTAT) */

#endif /* CY_PSOC5A... */

#endif /*  CY_PINS_shootSpeaker_H */


/* [] END OF FILE */
