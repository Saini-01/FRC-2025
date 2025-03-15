/*******************************************************************************
* File Name: shootSpeaker.h  
* Version 2.20
*
* Description:
*  This file contains the Alias definitions for Per-Pin APIs in cypins.h. 
*  Information on using these APIs can be found in the System Reference Guide.
*
* Note:
*
********************************************************************************
* Copyright 2008-2015, Cypress Semiconductor Corporation.  All rights reserved.
* You may use this file only in accordance with the license, terms, conditions, 
* disclaimers, and limitations in the end user license agreement accompanying 
* the software package with which this file was provided.
*******************************************************************************/

#if !defined(CY_PINS_shootSpeaker_ALIASES_H) /* Pins shootSpeaker_ALIASES_H */
#define CY_PINS_shootSpeaker_ALIASES_H

#include "cytypes.h"
#include "cyfitter.h"


/***************************************
*              Constants        
***************************************/
#define shootSpeaker_0			(shootSpeaker__0__PC)
#define shootSpeaker_0_INTR	((uint16)((uint16)0x0001u << shootSpeaker__0__SHIFT))

#define shootSpeaker_INTR_ALL	 ((uint16)(shootSpeaker_0_INTR))

#endif /* End Pins shootSpeaker_ALIASES_H */


/* [] END OF FILE */
